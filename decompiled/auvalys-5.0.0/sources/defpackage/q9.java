package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q9 extends tt3 {
    public final /* synthetic */ byte k;

    public /* synthetic */ q9(byte b) {
        this.k = b;
    }

    @Override // defpackage.tt3
    public final n69 B0(Context context, Object obj) {
        switch (this.k) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            default:
                if (st3.m(context, (String) obj) == 0) {
                    return new n69((byte) 13);
                }
                return null;
        }
    }

    @Override // defpackage.tt3
    public final Object G0(Intent intent, int i) {
        byte b = this.k;
        List arrayList = ge2.X;
        z = false;
        boolean z = false;
        switch (b) {
            case 0:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 1:
                if (i != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return arrayList;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Uri data = intent.getData();
                if (data != null) {
                    linkedHashSet.add(data);
                }
                ClipData clipData = intent.getClipData();
                if (clipData == null && linkedHashSet.isEmpty()) {
                    return arrayList;
                }
                if (clipData != null) {
                    int itemCount = clipData.getItemCount();
                    for (int i2 = 0; i2 < itemCount; i2++) {
                        Uri uri = clipData.getItemAt(i2).getUri();
                        if (uri != null) {
                            linkedHashSet.add(uri);
                        }
                    }
                }
                return new ArrayList(linkedHashSet);
            case 2:
                if (i != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return arrayList;
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                Uri data2 = intent.getData();
                if (data2 != null) {
                    linkedHashSet2.add(data2);
                }
                ClipData clipData2 = intent.getClipData();
                if (clipData2 == null && linkedHashSet2.isEmpty()) {
                    return arrayList;
                }
                if (clipData2 != null) {
                    int itemCount2 = clipData2.getItemCount();
                    for (int i3 = 0; i3 < itemCount2; i3++) {
                        Uri uri2 = clipData2.getItemAt(i3).getUri();
                        if (uri2 != null) {
                            linkedHashSet2.add(uri2);
                        }
                    }
                }
                return new ArrayList(linkedHashSet2);
            case 3:
                if (i != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return null;
                }
                Uri data3 = intent.getData();
                if (data3 != null) {
                    return data3;
                }
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                Uri data4 = intent.getData();
                if (data4 != null) {
                    linkedHashSet3.add(data4);
                }
                ClipData clipData3 = intent.getClipData();
                if (clipData3 != null || !linkedHashSet3.isEmpty()) {
                    if (clipData3 != null) {
                        int itemCount3 = clipData3.getItemCount();
                        for (int i4 = 0; i4 < itemCount3; i4++) {
                            Uri uri3 = clipData3.getItemAt(i4).getUri();
                            if (uri3 != null) {
                                linkedHashSet3.add(uri3);
                            }
                        }
                    }
                    arrayList = new ArrayList(linkedHashSet3);
                }
                return (Uri) i81.L0(arrayList);
            default:
                if (intent == null || i != -1) {
                    return Boolean.FALSE;
                }
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra != null) {
                    int length = intArrayExtra.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 < length) {
                            if (intArrayExtra[i5] == 0) {
                                z = true;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }

    @Override // defpackage.tt3
    public final Intent x0(Context context, Object obj) {
        Intent intent;
        switch (this.k) {
            case 0:
                Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", (String[]) obj).setType("*/*");
                type.getClass();
                return type;
            case 1:
                Intent type2 = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", (String[]) obj).putExtra("android.intent.extra.ALLOW_MULTIPLE", true).setType("*/*");
                type2.getClass();
                return type2;
            case 2:
                id6 id6Var = (id6) obj;
                int i = Build.VERSION.SDK_INT;
                if (i >= 33 || (i >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                    Intent intent2 = new Intent("android.provider.action.PICK_IMAGES");
                    intent2.setType(r55.U(id6Var.a));
                    int iMin = Math.min(10, id6Var.b);
                    if (iMin <= 1 || iMin > MediaStore.getPickImagesMaxLimit()) {
                        qi0.n("Max items must be greater than 1 and lesser than or equal to MediaStore.getPickImagesMaxLimit()");
                        return null;
                    }
                    intent2.putExtra("android.provider.extra.PICK_IMAGES_MAX", iMin);
                    id6Var.c.getClass();
                    intent2.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", 1);
                    intent2.putExtra("android.provider.extra.PICK_IMAGES_IN_ORDER", false);
                    return intent2;
                }
                if (r55.S(context) == null) {
                    Intent intent3 = new Intent("android.intent.action.OPEN_DOCUMENT");
                    intent3.setType(r55.U(id6Var.a));
                    intent3.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                    if (intent3.getType() == null) {
                        intent3.setType("*/*");
                        intent3.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                    }
                    return intent3;
                }
                ResolveInfo resolveInfoS = r55.S(context);
                if (resolveInfoS == null) {
                    qi0.p("Required value was null.");
                    return null;
                }
                ActivityInfo activityInfo = resolveInfoS.activityInfo;
                Intent intent4 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
                intent4.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                intent4.setType(r55.U(id6Var.a));
                int iMin2 = Math.min(10, id6Var.b);
                if (iMin2 <= 1) {
                    qi0.n("Max items must be greater than 1");
                    return null;
                }
                intent4.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_MAX", iMin2);
                id6Var.c.getClass();
                intent4.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", 1);
                intent4.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_IN_ORDER", false);
                return intent4;
            case 3:
                id6 id6Var2 = (id6) obj;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 33 || (i2 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
                    intent = new Intent("android.provider.action.PICK_IMAGES");
                    intent.setType(r55.U(id6Var2.a));
                    id6Var2.c.getClass();
                    intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", 1);
                } else {
                    if (r55.S(context) != null) {
                        ResolveInfo resolveInfoS2 = r55.S(context);
                        if (resolveInfoS2 == null) {
                            qi0.p("Required value was null.");
                            return null;
                        }
                        ActivityInfo activityInfo2 = resolveInfoS2.activityInfo;
                        Intent intent5 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
                        intent5.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
                        intent5.setType(r55.U(id6Var2.a));
                        id6Var2.c.getClass();
                        intent5.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", 1);
                        return intent5;
                    }
                    intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                    intent.setType(r55.U(id6Var2.a));
                    if (intent.getType() == null) {
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                    }
                }
                return intent;
            default:
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{(String) obj});
                intentPutExtra.getClass();
                return intentPutExtra;
        }
    }
}
