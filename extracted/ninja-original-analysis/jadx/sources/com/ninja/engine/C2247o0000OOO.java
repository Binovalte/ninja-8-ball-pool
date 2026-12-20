package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.ref.WeakReference;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.o0000OOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2247o0000OOO {
    public static final String OooO = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY";
    public static final String OooO0Oo = "AccessibilityNodeInfo.roleDescription";
    public static final String OooO0o = "androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY";
    public static final String OooO0o0 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY";
    public static final String OooO0oO = "androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY";
    public static final String OooO0oo = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY";
    public static final String OooOO0 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY";
    public static final String OooOO0O = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY";
    public static final String OooOO0o = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY";
    public static final String OooOOO = "androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY";
    public static final String OooOOO0 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY";
    public static final String OooOOOO = "androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY";
    public static final String OooOOOo = "androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY";
    public static final String OooOOo = "androidx.view.accessibility.AccessibilityNodeInfoCompat.MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY";
    public static final String OooOOo0 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY";
    public static final int OooOOoo = 1;
    public static final int OooOo = 64;
    public static final int OooOo0 = 4;
    public static final int OooOo00 = 2;
    public static final int OooOo0O = 8;
    public static final int OooOo0o = 32;
    public static final int OooOoO = 67108864;
    public static final int OooOoO0 = 8388608;
    public static final int OooOoOO = 1;
    public static final int OooOoo = 4;
    public static final int OooOoo0 = 2;
    public static final int OooOooO = 8;
    public static final int OooOooo = 16;
    public static final int Oooo = 32768;
    public static final int Oooo0 = 256;
    public static final int Oooo000 = 32;
    public static final int Oooo00O = 64;
    public static final int Oooo00o = 128;
    public static final int Oooo0O0 = 512;
    public static final int Oooo0OO = 1024;
    public static final int Oooo0o = 4096;
    public static final int Oooo0o0 = 2048;
    public static final int Oooo0oO = 8192;
    public static final int Oooo0oo = 16384;
    public static final int OoooO = 524288;
    public static final int OoooO0 = 131072;
    public static final int OoooO00 = 65536;
    public static final int OoooO0O = 262144;
    public static final int OoooOO0 = 1048576;
    public static final String OoooOOO = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT";
    public static final String OoooOOo = "ACTION_ARGUMENT_HTML_ELEMENT_STRING";
    public static final String OoooOo0 = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN";
    public static final String OoooOoO = "ACTION_ARGUMENT_SELECTION_START_INT";
    public static final String OoooOoo = "ACTION_ARGUMENT_SELECTION_END_INT";
    public static final String Ooooo00 = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE";
    public static final String Ooooo0o = "android.view.accessibility.action.ARGUMENT_ROW_INT";
    public static final String OooooO0 = "android.view.accessibility.action.ARGUMENT_COLUMN_INT";
    public static final String OooooOO = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE";
    public static final String OooooOo = "ACTION_ARGUMENT_MOVE_WINDOW_X";

    @SuppressLint({"ActionValue"})
    public static final String Oooooo = "android.view.accessibility.action.ARGUMENT_PRESS_AND_HOLD_DURATION_MILLIS_INT";
    public static final String Oooooo0 = "ACTION_ARGUMENT_MOVE_WINDOW_Y";
    public static final String OoooooO = "androidx.core.view.accessibility.action.ARGUMENT_DIRECTION_INT";
    public static final String Ooooooo = "androidx.core.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT";
    public static int o000OOo = 0;
    public static final int o000oOoO = 2097152;
    public static final int o00O0O = 1;
    public static final int o00Oo0 = 2;
    public static final int o00Ooo = 4;
    public static final int o00o0O = 8;
    public static final String o00oO0O = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH";
    public static final String o00oO0o = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX";
    public static final int o00ooo = 16;

    @SuppressLint({"MinMaxConstant"})
    public static final int o0O0O00 = 50;
    public static final int o0OO00O = 16;
    public static final int o0OOO0o = 4;
    public static final int o0Oo0oo = 8;
    public static final int o0OoOo0 = 1;
    public static final int o0ooOO0 = 20000;
    public static final int o0ooOOo = 1;
    public static final int o0ooOoO = 2;
    public static final String oo000o = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY";
    public static final int oo0o0Oo = 32;
    public static final int ooOO = 2;
    public final AccessibilityNodeInfo OooO00o;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int OooO0O0 = -1;
    public int OooO0OO = -1;

    /* JADX INFO: renamed from: com.ninja.engine.o0000OOO$OooO */
    public static final class OooO {
        public final AccessibilityNodeInfo.TouchDelegateInfo OooO00o;

        public OooO(@InterfaceC1485da AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo) {
            this.OooO00o = touchDelegateInfo;
        }

        @InterfaceC0711Ka
        public Region OooO00o(@InterfaceC4663ooOoOooO(from = 0) int i) {
            if (Build.VERSION.SDK_INT >= 29) {
                return this.OooO00o.getRegionAt(i);
            }
            return null;
        }

        @InterfaceC4663ooOoOooO(from = 0)
        public int OooO0O0() {
            if (Build.VERSION.SDK_INT >= 29) {
                return this.OooO00o.getRegionCount();
            }
            return 0;
        }

        @InterfaceC0711Ka
        public C2247o0000OOO OooO0OO(@InterfaceC1485da Region region) {
            AccessibilityNodeInfo targetForRegion;
            if (Build.VERSION.SDK_INT < 29 || (targetForRegion = this.OooO00o.getTargetForRegion(region)) == null) {
                return null;
            }
            return C2247o0000OOO.o000oooO(targetForRegion);
        }

        public OooO(@InterfaceC1485da Map<Region, View> map) {
            this.OooO00o = Build.VERSION.SDK_INT >= 29 ? C2255o0000OoO.OooO00o(map) : null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0000OOO$OooO00o */
    public static class OooO00o {
        public static final String OooO0o0 = "A11yActionCompat";
        public static final OooO00o OooOoo;
        public static final OooO00o OooOoo0;
        public static final OooO00o OooOooO;
        public static final OooO00o OooOooo;
        public static final OooO00o Oooo;

        @InterfaceC1485da
        public static final OooO00o Oooo0;
        public static final OooO00o Oooo000;
        public static final OooO00o Oooo00O;

        @InterfaceC1485da
        public static final OooO00o Oooo00o;

        @InterfaceC1485da
        public static final OooO00o Oooo0O0;

        @InterfaceC1485da
        public static final OooO00o Oooo0OO;
        public static final OooO00o Oooo0o;
        public static final OooO00o Oooo0o0;
        public static final OooO00o Oooo0oO;
        public static final OooO00o Oooo0oo;

        @InterfaceC1485da
        public static final OooO00o OoooO;

        @InterfaceC1485da
        public static final OooO00o OoooO0;

        @InterfaceC1485da
        public static final OooO00o OoooO00;

        @InterfaceC1485da
        public static final OooO00o OoooO0O;

        @InterfaceC1485da
        public static final OooO00o OoooOO0;

        @InterfaceC1485da
        @InterfaceC5173sc(markerClass = {C2802o0Oo0oO0.OooO0O0.class})
        public static final OooO00o OoooOOO;

        @InterfaceC1485da
        public static final OooO00o o000oOoO;
        public final Object OooO00o;
        public final int OooO0O0;
        public final Class<? extends InterfaceC2257o0000o.OooO00o> OooO0OO;

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public final InterfaceC2257o0000o OooO0Oo;
        public static final OooO00o OooO0o = new OooO00o(1, null);
        public static final OooO00o OooO0oO = new OooO00o(2, null);
        public static final OooO00o OooO0oo = new OooO00o(4, null);
        public static final OooO00o OooO = new OooO00o(8, null);
        public static final OooO00o OooOO0 = new OooO00o(16, null);
        public static final OooO00o OooOO0O = new OooO00o(32, null);
        public static final OooO00o OooOO0o = new OooO00o(64, null);
        public static final OooO00o OooOOO0 = new OooO00o(128, null);
        public static final OooO00o OooOOO = new OooO00o(256, (CharSequence) null, (Class<? extends InterfaceC2257o0000o.OooO00o>) InterfaceC2257o0000o.OooO0O0.class);
        public static final OooO00o OooOOOO = new OooO00o(512, (CharSequence) null, (Class<? extends InterfaceC2257o0000o.OooO00o>) InterfaceC2257o0000o.OooO0O0.class);
        public static final OooO00o OooOOOo = new OooO00o(1024, (CharSequence) null, (Class<? extends InterfaceC2257o0000o.OooO00o>) InterfaceC2257o0000o.OooO0OO.class);
        public static final OooO00o OooOOo0 = new OooO00o(2048, (CharSequence) null, (Class<? extends InterfaceC2257o0000o.OooO00o>) InterfaceC2257o0000o.OooO0OO.class);
        public static final OooO00o OooOOo = new OooO00o(4096, null);
        public static final OooO00o OooOOoo = new OooO00o(8192, null);
        public static final OooO00o OooOo00 = new OooO00o(16384, null);
        public static final OooO00o OooOo0 = new OooO00o(32768, null);
        public static final OooO00o OooOo0O = new OooO00o(65536, null);
        public static final OooO00o OooOo0o = new OooO00o(131072, (CharSequence) null, (Class<? extends InterfaceC2257o0000o.OooO00o>) InterfaceC2257o0000o.C2260OooO0oO.class);
        public static final OooO00o OooOo = new OooO00o(262144, null);
        public static final OooO00o OooOoO0 = new OooO00o(524288, null);
        public static final OooO00o OooOoO = new OooO00o(1048576, null);
        public static final OooO00o OooOoOO = new OooO00o(2097152, (CharSequence) null, (Class<? extends InterfaceC2257o0000o.OooO00o>) InterfaceC2257o0000o.C2261OooO0oo.class);

        static {
            int i = Build.VERSION.SDK_INT;
            OooOoo0 = new OooO00o(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, android.R.id.accessibilityActionShowOnScreen, null, null, null);
            OooOoo = new OooO00o(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, android.R.id.accessibilityActionScrollToPosition, null, null, InterfaceC2257o0000o.C2259OooO0o0.class);
            OooOooO = new OooO00o(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, android.R.id.accessibilityActionScrollUp, null, null, null);
            OooOooo = new OooO00o(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, android.R.id.accessibilityActionScrollLeft, null, null, null);
            Oooo000 = new OooO00o(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, android.R.id.accessibilityActionScrollDown, null, null, null);
            Oooo00O = new OooO00o(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, android.R.id.accessibilityActionScrollRight, null, null, null);
            Oooo00o = new OooO00o(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, android.R.id.accessibilityActionPageUp, null, null, null);
            Oooo0 = new OooO00o(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, android.R.id.accessibilityActionPageDown, null, null, null);
            Oooo0O0 = new OooO00o(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, android.R.id.accessibilityActionPageLeft, null, null, null);
            Oooo0OO = new OooO00o(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, android.R.id.accessibilityActionPageRight, null, null, null);
            Oooo0o0 = new OooO00o(i >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, android.R.id.accessibilityActionContextClick, null, null, null);
            Oooo0o = new OooO00o(i >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, android.R.id.accessibilityActionSetProgress, null, null, InterfaceC2257o0000o.OooO0o.class);
            Oooo0oO = new OooO00o(i >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, android.R.id.accessibilityActionMoveWindow, null, null, InterfaceC2257o0000o.C2258OooO0Oo.class);
            Oooo0oo = new OooO00o(i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, android.R.id.accessibilityActionShowTooltip, null, null, null);
            Oooo = new OooO00o(i >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, android.R.id.accessibilityActionHideTooltip, null, null, null);
            OoooO00 = new OooO00o(i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, android.R.id.accessibilityActionPressAndHold, null, null, null);
            OoooO0 = new OooO00o(i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, android.R.id.accessibilityActionImeEnter, null, null, null);
            OoooO0O = new OooO00o(i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, android.R.id.accessibilityActionDragStart, null, null, null);
            OoooO = new OooO00o(i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, android.R.id.accessibilityActionDragDrop, null, null, null);
            OoooOO0 = new OooO00o(i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, android.R.id.accessibilityActionDragCancel, null, null, null);
            o000oOoO = new OooO00o(i >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, android.R.id.accessibilityActionShowTextSuggestions, null, null, null);
            OoooOOO = new OooO00o(i >= 34 ? C2248OooO0Oo.OooO00o() : null, android.R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public OooO00o(int i, CharSequence charSequence) {
            this(null, i, charSequence, null, null);
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public OooO00o OooO00o(CharSequence charSequence, InterfaceC2257o0000o interfaceC2257o0000o) {
            return new OooO00o(null, this.OooO0O0, charSequence, interfaceC2257o0000o, this.OooO0OO);
        }

        public int OooO0O0() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.OooO00o).getId();
        }

        public CharSequence OooO0OO() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.OooO00o).getLabel();
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public boolean OooO0Oo(View view, Bundle bundle) {
            if (this.OooO0Oo == null) {
                return false;
            }
            Class<? extends InterfaceC2257o0000o.OooO00o> cls = this.OooO0OO;
            InterfaceC2257o0000o.OooO00o oooO00o = null;
            if (cls != null) {
                try {
                    InterfaceC2257o0000o.OooO00o oooO00oNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                    try {
                        oooO00oNewInstance.OooO00o(bundle);
                        oooO00o = oooO00oNewInstance;
                    } catch (Exception unused) {
                        oooO00o = oooO00oNewInstance;
                        Class<? extends InterfaceC2257o0000o.OooO00o> cls2 = this.OooO0OO;
                        String name = cls2 == null ? "null" : cls2.getName();
                        StringBuilder sb = new StringBuilder();
                        sb.append("Failed to execute command with argument class ViewCommandArgument: ");
                        sb.append(name);
                    }
                } catch (Exception unused2) {
                }
            }
            return this.OooO0Oo.OooO00o(view, oooO00o);
        }

        public boolean equals(@InterfaceC0711Ka Object obj) {
            if (obj == null || !(obj instanceof OooO00o)) {
                return false;
            }
            Object obj2 = this.OooO00o;
            Object obj3 = ((OooO00o) obj).OooO00o;
            if (obj2 == null) {
                return obj3 == null;
            }
            return obj2.equals(obj3);
        }

        public int hashCode() {
            Object obj = this.OooO00o;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        @InterfaceC1485da
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("AccessibilityActionCompat: ");
            String strOooOOOO = C2247o0000OOO.OooOOOO(this.OooO0O0);
            if (strOooOOOO.equals("ACTION_UNKNOWN") && OooO0OO() != null) {
                strOooOOOO = OooO0OO().toString();
            }
            sb.append(strOooOOOO);
            return sb.toString();
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public OooO00o(int i, CharSequence charSequence, InterfaceC2257o0000o interfaceC2257o0000o) {
            this(null, i, charSequence, interfaceC2257o0000o, null);
        }

        public OooO00o(int i, CharSequence charSequence, Class<? extends InterfaceC2257o0000o.OooO00o> cls) {
            this(null, i, charSequence, null, cls);
        }

        public OooO00o(Object obj) {
            this(obj, 0, null, null, null);
        }

        public OooO00o(Object obj, int i, CharSequence charSequence, InterfaceC2257o0000o interfaceC2257o0000o, Class<? extends InterfaceC2257o0000o.OooO00o> cls) {
            this.OooO0O0 = i;
            this.OooO0Oo = interfaceC2257o0000o;
            this.OooO00o = obj == null ? new AccessibilityNodeInfo.AccessibilityAction(i, charSequence) : obj;
            this.OooO0OO = cls;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0000OOO$OooO0O0 */
    @InterfaceC1300am(30)
    public static class OooO0O0 {
        public static Object OooO00o(int i, float f, float f2, float f3) {
            return new AccessibilityNodeInfo.RangeInfo(i, f, f2, f3);
        }

        public static CharSequence OooO0O0(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        public static void OooO0OO(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0000OOO$OooO0OO */
    @InterfaceC1300am(33)
    public static class OooO0OO {
        public static void OooO(AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
            accessibilityNodeInfo.setTextSelectable(z);
        }

        public static C2250OooO0oO OooO00o(boolean z, int i, int i2, int i3, int i4, boolean z2, String str, String str2) {
            return new C2250OooO0oO(new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z).setColumnIndex(i).setRowIndex(i2).setColumnSpan(i3).setRowSpan(i4).setSelected(z2).setRowTitle(str).setColumnTitle(str2).build());
        }

        public static C2247o0000OOO OooO0O0(AccessibilityNodeInfo accessibilityNodeInfo, int i, int i2) {
            return C2247o0000OOO.o000oooo(accessibilityNodeInfo.getChild(i, i2));
        }

        public static String OooO0OO(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnTitle();
        }

        public static String OooO0Oo(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowTitle();
        }

        public static C2247o0000OOO OooO0o(AccessibilityNodeInfo accessibilityNodeInfo, int i) {
            return C2247o0000OOO.o000oooo(accessibilityNodeInfo.getParent(i));
        }

        public static AccessibilityNodeInfo.ExtraRenderingInfo OooO0o0(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExtraRenderingInfo();
        }

        public static String OooO0oO(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        public static boolean OooO0oo(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }

        public static void OooOO0(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
            accessibilityNodeInfo.setUniqueId(str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0000OOO$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(34)
    public static class C2248OooO0Oo {
        public static void OooO(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setContainerTitle(charSequence);
        }

        public static AccessibilityNodeInfo.AccessibilityAction OooO00o() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        public static void OooO0O0(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static CharSequence OooO0OO(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static long OooO0Oo(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getMinDurationBetweenContentChanges().toMillis();
        }

        public static boolean OooO0o(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }

        public static boolean OooO0o0(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.hasRequestInitialAccessibilityFocus();
        }

        public static void OooO0oO(AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
            accessibilityNodeInfo.setAccessibilityDataSensitive(z);
        }

        public static void OooO0oo(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.setBoundsInWindow(rect);
        }

        public static void OooOO0(AccessibilityNodeInfo accessibilityNodeInfo, long j) {
            accessibilityNodeInfo.setMinDurationBetweenContentChanges(Duration.ofMillis(j));
        }

        public static void OooOO0O(AccessibilityNodeInfo accessibilityNodeInfo, View view, boolean z) {
            accessibilityNodeInfo.setQueryFromAppProcessEnabled(view, z);
        }

        public static void OooOO0o(AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
            accessibilityNodeInfo.setRequestInitialAccessibilityFocus(z);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0000OOO$OooO0o */
    public static class OooO0o {
        public static final int OooO0O0 = 0;
        public static final int OooO0OO = 1;
        public static final int OooO0Oo = 2;
        public static final int OooO0o0 = -1;
        public final Object OooO00o;

        /* JADX INFO: renamed from: com.ninja.engine.o0000OOO$OooO0o$OooO00o */
        public static final class OooO00o {
            public int OooO0Oo;
            public int OooO00o = 0;
            public int OooO0O0 = 0;
            public boolean OooO0OO = false;
            public int OooO0o0 = -1;
            public int OooO0o = -1;

            @InterfaceC1485da
            public OooO0o OooO00o() {
                return Build.VERSION.SDK_INT >= 35 ? C2249OooO0o0.OooO00o(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo, this.OooO0o0, this.OooO0o) : OooO0o.OooO0oo(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo);
            }

            @InterfaceC1485da
            public OooO00o OooO0O0(int i) {
                this.OooO0O0 = i;
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooO0OO(boolean z) {
                this.OooO0OO = z;
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooO0Oo(int i) {
                this.OooO0o = i;
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooO0o(int i) {
                this.OooO00o = i;
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooO0o0(int i) {
                this.OooO0o0 = i;
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooO0oO(int i) {
                this.OooO0Oo = i;
                return this;
            }
        }

        public OooO0o(Object obj) {
            this.OooO00o = obj;
        }

        public static OooO0o OooO0oO(int i, int i2, boolean z) {
            return new OooO0o(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z));
        }

        public static OooO0o OooO0oo(int i, int i2, boolean z, int i3) {
            return new OooO0o(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3));
        }

        public int OooO00o() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.OooO00o).getColumnCount();
        }

        public int OooO0O0() {
            if (Build.VERSION.SDK_INT >= 35) {
                return C2249OooO0o0.OooO0O0(this.OooO00o);
            }
            return -1;
        }

        public int OooO0OO() {
            if (Build.VERSION.SDK_INT >= 35) {
                return C2249OooO0o0.OooO0OO(this.OooO00o);
            }
            return -1;
        }

        public int OooO0Oo() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.OooO00o).getRowCount();
        }

        public boolean OooO0o() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.OooO00o).isHierarchical();
        }

        public int OooO0o0() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.OooO00o).getSelectionMode();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0000OOO$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(35)
    public static class C2249OooO0o0 {
        public static OooO0o OooO00o(int i, int i2, boolean z, int i3, int i4, int i5) {
            return new OooO0o.OooO00o().OooO0o(i).OooO0O0(i2).OooO0OO(z).OooO0oO(i3).OooO0o0(i4).OooO0Oo(i5).OooO00o();
        }

        public static int OooO0O0(Object obj) {
            return ((AccessibilityNodeInfo.CollectionInfo) obj).getImportantForAccessibilityItemCount();
        }

        public static int OooO0OO(Object obj) {
            return ((AccessibilityNodeInfo.CollectionInfo) obj).getItemCount();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0000OOO$OooO0oO, reason: case insensitive filesystem */
    public static class C2250OooO0oO {
        public final Object OooO00o;

        /* JADX INFO: renamed from: com.ninja.engine.o0000OOO$OooO0oO$OooO00o */
        public static final class OooO00o {
            public boolean OooO00o;
            public int OooO0O0;
            public int OooO0OO;
            public int OooO0Oo;
            public boolean OooO0o;
            public int OooO0o0;
            public String OooO0oO;
            public String OooO0oo;

            @InterfaceC1485da
            public OooO00o OooO(boolean z) {
                this.OooO0o = z;
                return this;
            }

            @InterfaceC1485da
            public C2250OooO0oO OooO00o() {
                return Build.VERSION.SDK_INT >= 33 ? OooO0OO.OooO00o(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo, this.OooO0o0, this.OooO0o, this.OooO0oO, this.OooO0oo) : new C2250OooO0oO(AccessibilityNodeInfo.CollectionItemInfo.obtain(this.OooO0OO, this.OooO0o0, this.OooO0O0, this.OooO0Oo, this.OooO00o, this.OooO0o));
            }

            @InterfaceC1485da
            public OooO00o OooO0O0(int i) {
                this.OooO0O0 = i;
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooO0OO(int i) {
                this.OooO0Oo = i;
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooO0Oo(@InterfaceC0711Ka String str) {
                this.OooO0oo = str;
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooO0o(int i) {
                this.OooO0OO = i;
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooO0o0(boolean z) {
                this.OooO00o = z;
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooO0oO(int i) {
                this.OooO0o0 = i;
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooO0oo(@InterfaceC0711Ka String str) {
                this.OooO0oO = str;
                return this;
            }
        }

        public C2250OooO0oO(Object obj) {
            this.OooO00o = obj;
        }

        public static C2250OooO0oO OooO(int i, int i2, int i3, int i4, boolean z) {
            return new C2250OooO0oO(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z));
        }

        public static C2250OooO0oO OooOO0(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            return new C2250OooO0oO(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2));
        }

        public int OooO00o() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.OooO00o).getColumnIndex();
        }

        public int OooO0O0() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.OooO00o).getColumnSpan();
        }

        @InterfaceC0711Ka
        public String OooO0OO() {
            if (Build.VERSION.SDK_INT >= 33) {
                return OooO0OO.OooO0OO(this.OooO00o);
            }
            return null;
        }

        public int OooO0Oo() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.OooO00o).getRowIndex();
        }

        @InterfaceC0711Ka
        public String OooO0o() {
            if (Build.VERSION.SDK_INT >= 33) {
                return OooO0OO.OooO0Oo(this.OooO00o);
            }
            return null;
        }

        public int OooO0o0() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.OooO00o).getRowSpan();
        }

        @Deprecated
        public boolean OooO0oO() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.OooO00o).isHeading();
        }

        public boolean OooO0oo() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.OooO00o).isSelected();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0000OOO$OooO0oo, reason: case insensitive filesystem */
    public static class C2251OooO0oo {
        public static final int OooO0O0 = 0;
        public static final int OooO0OO = 1;
        public static final int OooO0Oo = 2;
        public final Object OooO00o;

        public C2251OooO0oo(int i, float f, float f2, float f3) {
            this.OooO00o = Build.VERSION.SDK_INT >= 30 ? OooO0O0.OooO00o(i, f, f2, f3) : AccessibilityNodeInfo.RangeInfo.obtain(i, f, f2, f3);
        }

        public static C2251OooO0oo OooO0o0(int i, float f, float f2, float f3) {
            return new C2251OooO0oo(AccessibilityNodeInfo.RangeInfo.obtain(i, f, f2, f3));
        }

        public float OooO00o() {
            return ((AccessibilityNodeInfo.RangeInfo) this.OooO00o).getCurrent();
        }

        public float OooO0O0() {
            return ((AccessibilityNodeInfo.RangeInfo) this.OooO00o).getMax();
        }

        public float OooO0OO() {
            return ((AccessibilityNodeInfo.RangeInfo) this.OooO00o).getMin();
        }

        public int OooO0Oo() {
            return ((AccessibilityNodeInfo.RangeInfo) this.OooO00o).getType();
        }

        public C2251OooO0oo(Object obj) {
            this.OooO00o = obj;
        }
    }

    public C2247o0000OOO(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.OooO00o = accessibilityNodeInfo;
    }

    public static String OooOOOO(int i) {
        if (i == 1) {
            return "ACTION_FOCUS";
        }
        if (i == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case android.R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case android.R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i) {
                    case android.R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case android.R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case android.R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case android.R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case android.R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case android.R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case android.R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case android.R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i) {
                            case android.R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case android.R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case android.R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case android.R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case android.R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case android.R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case android.R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i) {
                                    case android.R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case android.R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case android.R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case android.R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static ClickableSpan[] OooOoO(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    public static C2247o0000OOO o0000(View view, int i) {
        return o000oooo(AccessibilityNodeInfo.obtain(view, i));
    }

    public static C2247o0000OOO o00000oO() {
        return o000oooO(AccessibilityNodeInfo.obtain());
    }

    public static C2247o0000OOO o00000oo(View view) {
        return o000oooO(AccessibilityNodeInfo.obtain(view));
    }

    public static C2247o0000OOO o0000O00(C2247o0000OOO c2247o0000OOO) {
        return o000oooO(AccessibilityNodeInfo.obtain(c2247o0000OOO.OooO00o));
    }

    public static C2247o0000OOO o000oooO(@InterfaceC1485da AccessibilityNodeInfo accessibilityNodeInfo) {
        return new C2247o0000OOO(accessibilityNodeInfo);
    }

    public static C2247o0000OOO o000oooo(Object obj) {
        if (obj != null) {
            return new C2247o0000OOO(obj);
        }
        return null;
    }

    public final List<Integer> OooO(String str) {
        ArrayList<Integer> integerArrayList = this.OooO00o.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.OooO00o.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    public void OooO00o(int i) {
        this.OooO00o.addAction(i);
    }

    public void OooO0O0(OooO00o oooO00o) {
        this.OooO00o.addAction((AccessibilityNodeInfo.AccessibilityAction) oooO00o.OooO00o);
    }

    public void OooO0OO(View view) {
        this.OooO00o.addChild(view);
    }

    public void OooO0Oo(View view, int i) {
        this.OooO00o.addChild(view, i);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooO0o(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            OooO0oo();
            o0000OO(view);
            ClickableSpan[] clickableSpanArrOooOoO = OooOoO(charSequence);
            if (clickableSpanArrOooOoO == null || clickableSpanArrOooOoO.length <= 0) {
                return;
            }
            Oooo00o().putInt(OooOOO0, C4024ok.C4026OooO0o0.OooO00o);
            SparseArray<WeakReference<ClickableSpan>> sparseArrayOoooO0 = OoooO0(view);
            for (int i = 0; i < clickableSpanArrOooOoO.length; i++) {
                int iO00Oo0 = o00Oo0(clickableSpanArrOooOoO[i], sparseArrayOoooO0);
                sparseArrayOoooO0.put(iO00Oo0, new WeakReference<>(clickableSpanArrOooOoO[i]));
                OooO0o0(clickableSpanArrOooOoO[i], (Spanned) charSequence, iO00Oo0);
            }
        }
    }

    public final void OooO0o0(ClickableSpan clickableSpan, Spanned spanned, int i) {
        OooO(OooOO0).add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        OooO(OooOO0O).add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        OooO(OooOO0o).add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        OooO(OooO).add(Integer.valueOf(i));
    }

    public boolean OooO0oO() {
        return this.OooO00o.canOpenPopup();
    }

    public final void OooO0oo() {
        this.OooO00o.getExtras().remove(OooOO0);
        this.OooO00o.getExtras().remove(OooOO0O);
        this.OooO00o.getExtras().remove(OooOO0o);
        this.OooO00o.getExtras().remove(OooO);
    }

    public List<C2247o0000OOO> OooOO0(String str) {
        ArrayList arrayList = new ArrayList();
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText = this.OooO00o.findAccessibilityNodeInfosByText(str);
        int size = listFindAccessibilityNodeInfosByText.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(o000oooO(listFindAccessibilityNodeInfosByText.get(i)));
        }
        return arrayList;
    }

    public List<C2247o0000OOO> OooOO0O(String str) {
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId = this.OooO00o.findAccessibilityNodeInfosByViewId(str);
        ArrayList arrayList = new ArrayList();
        Iterator<AccessibilityNodeInfo> it = listFindAccessibilityNodeInfosByViewId.iterator();
        while (it.hasNext()) {
            arrayList.add(o000oooO(it.next()));
        }
        return arrayList;
    }

    public C2247o0000OOO OooOO0o(int i) {
        return o000oooo(this.OooO00o.findFocus(i));
    }

    public List<OooO00o> OooOOO() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.OooO00o.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new OooO00o(actionList.get(i)));
        }
        return arrayList;
    }

    public C2247o0000OOO OooOOO0(int i) {
        return o000oooo(this.OooO00o.focusSearch(i));
    }

    @Deprecated
    public int OooOOOo() {
        return this.OooO00o.getActions();
    }

    public final boolean OooOOo(int i) {
        Bundle bundleOooo00o = Oooo00o();
        return bundleOooo00o != null && (bundleOooo00o.getInt(OooO0oo, 0) & i) == i;
    }

    @InterfaceC1485da
    public List<String> OooOOo0() {
        return Build.VERSION.SDK_INT >= 26 ? this.OooO00o.getAvailableExtraData() : Collections.emptyList();
    }

    @Deprecated
    public void OooOOoo(Rect rect) {
        this.OooO00o.getBoundsInParent(rect);
    }

    public int OooOo() {
        return this.OooO00o.getChildCount();
    }

    public void OooOo0(@InterfaceC1485da Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            C2248OooO0Oo.OooO0O0(this.OooO00o, rect);
            return;
        }
        Rect rect2 = (Rect) this.OooO00o.getExtras().getParcelable(OooOOo0);
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public void OooOo00(Rect rect) {
        this.OooO00o.getBoundsInScreen(rect);
    }

    public C2247o0000OOO OooOo0O(int i) {
        return o000oooo(this.OooO00o.getChild(i));
    }

    @InterfaceC0711Ka
    public C2247o0000OOO OooOo0o(int i, int i2) {
        return Build.VERSION.SDK_INT >= 33 ? OooO0OO.OooO0O0(this.OooO00o, i, i2) : OooOo0O(i);
    }

    public CharSequence OooOoO0() {
        return this.OooO00o.getClassName();
    }

    public OooO0o OooOoOO() {
        AccessibilityNodeInfo.CollectionInfo collectionInfo = this.OooO00o.getCollectionInfo();
        if (collectionInfo != null) {
            return new OooO0o(collectionInfo);
        }
        return null;
    }

    @InterfaceC0711Ka
    public CharSequence OooOoo() {
        return Build.VERSION.SDK_INT >= 34 ? C2248OooO0Oo.OooO0OO(this.OooO00o) : this.OooO00o.getExtras().getCharSequence(OooOOOo);
    }

    public C2250OooO0oO OooOoo0() {
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = this.OooO00o.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            return new C2250OooO0oO(collectionItemInfo);
        }
        return null;
    }

    public CharSequence OooOooO() {
        return this.OooO00o.getContentDescription();
    }

    public int OooOooo() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.OooO00o.getDrawingOrder();
        }
        return 0;
    }

    public long Oooo() {
        return Build.VERSION.SDK_INT >= 34 ? C2248OooO0Oo.OooO0Oo(this.OooO00o) : this.OooO00o.getExtras().getLong(OooOOo);
    }

    @InterfaceC0711Ka
    public CharSequence Oooo0() {
        return Build.VERSION.SDK_INT >= 26 ? this.OooO00o.getHintText() : this.OooO00o.getExtras().getCharSequence(OooO0oO);
    }

    public CharSequence Oooo000() {
        return this.OooO00o.getError();
    }

    @InterfaceC0711Ka
    public AccessibilityNodeInfo.ExtraRenderingInfo Oooo00O() {
        if (Build.VERSION.SDK_INT >= 33) {
            return OooO0OO.OooO0o0(this.OooO00o);
        }
        return null;
    }

    public Bundle Oooo00o() {
        return this.OooO00o.getExtras();
    }

    @Deprecated
    public Object Oooo0O0() {
        return this.OooO00o;
    }

    public int Oooo0OO() {
        return this.OooO00o.getInputType();
    }

    public C2247o0000OOO Oooo0o() {
        return o000oooo(this.OooO00o.getLabeledBy());
    }

    public C2247o0000OOO Oooo0o0() {
        return o000oooo(this.OooO00o.getLabelFor());
    }

    public int Oooo0oO() {
        return this.OooO00o.getLiveRegion();
    }

    public int Oooo0oo() {
        return this.OooO00o.getMaxTextLength();
    }

    @InterfaceC0711Ka
    public CharSequence OoooO() {
        return Build.VERSION.SDK_INT >= 28 ? this.OooO00o.getPaneTitle() : this.OooO00o.getExtras().getCharSequence(OooO0o0);
    }

    public final SparseArray<WeakReference<ClickableSpan>> OoooO0(View view) {
        SparseArray<WeakReference<ClickableSpan>> sparseArrayOoooOo0 = OoooOo0(view);
        if (sparseArrayOoooOo0 != null) {
            return sparseArrayOoooOo0;
        }
        SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
        view.setTag(C4024ok.C4026OooO0o0.Oooooo0, sparseArray);
        return sparseArray;
    }

    public int OoooO00() {
        return this.OooO00o.getMovementGranularities();
    }

    public CharSequence OoooO0O() {
        return this.OooO00o.getPackageName();
    }

    public C2247o0000OOO OoooOO0() {
        return o000oooo(this.OooO00o.getParent());
    }

    public C2251OooO0oo OoooOOO() {
        AccessibilityNodeInfo.RangeInfo rangeInfo = this.OooO00o.getRangeInfo();
        if (rangeInfo != null) {
            return new C2251OooO0oo(rangeInfo);
        }
        return null;
    }

    @InterfaceC0711Ka
    public CharSequence OoooOOo() {
        return this.OooO00o.getExtras().getCharSequence(OooO0Oo);
    }

    public final SparseArray<WeakReference<ClickableSpan>> OoooOo0(View view) {
        return (SparseArray) view.getTag(C4024ok.C4026OooO0o0.Oooooo0);
    }

    @InterfaceC0711Ka
    public CharSequence OoooOoO() {
        return Build.VERSION.SDK_INT >= 30 ? OooO0O0.OooO0O0(this.OooO00o) : this.OooO00o.getExtras().getCharSequence(OooOOO);
    }

    public CharSequence OoooOoo() {
        if (!o00O0O()) {
            return this.OooO00o.getText();
        }
        List<Integer> listOooO = OooO(OooOO0);
        List<Integer> listOooO2 = OooO(OooOO0O);
        List<Integer> listOooO3 = OooO(OooOO0o);
        List<Integer> listOooO4 = OooO(OooO);
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.OooO00o.getText(), 0, this.OooO00o.getText().length()));
        for (int i = 0; i < listOooO.size(); i++) {
            spannableString.setSpan(new C0917OoooOOO(listOooO4.get(i).intValue(), this, Oooo00o().getInt(OooOOO0)), listOooO.get(i).intValue(), listOooO2.get(i).intValue(), listOooO3.get(i).intValue());
        }
        return spannableString;
    }

    public int Ooooo00() {
        return this.OooO00o.getTextSelectionEnd();
    }

    public int Ooooo0o() {
        return this.OooO00o.getTextSelectionStart();
    }

    @InterfaceC0711Ka
    public CharSequence OooooO0() {
        return Build.VERSION.SDK_INT >= 28 ? this.OooO00o.getTooltipText() : this.OooO00o.getExtras().getCharSequence(OooO0o);
    }

    @InterfaceC0711Ka
    public OooO OooooOO() {
        AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo;
        if (Build.VERSION.SDK_INT < 29 || (touchDelegateInfo = this.OooO00o.getTouchDelegateInfo()) == null) {
            return null;
        }
        return new OooO(touchDelegateInfo);
    }

    public C2247o0000OOO OooooOo() {
        if (Build.VERSION.SDK_INT >= 22) {
            return o000oooo(this.OooO00o.getTraversalAfter());
        }
        return null;
    }

    @InterfaceC0711Ka
    public String Oooooo() {
        return Build.VERSION.SDK_INT >= 33 ? OooO0OO.OooO0oO(this.OooO00o) : this.OooO00o.getExtras().getString(OooOOOO);
    }

    public C2247o0000OOO Oooooo0() {
        if (Build.VERSION.SDK_INT >= 22) {
            return o000oooo(this.OooO00o.getTraversalBefore());
        }
        return null;
    }

    public String OoooooO() {
        return this.OooO00o.getViewIdResourceName();
    }

    public C2266o0000oO0 Ooooooo() {
        return C2266o0000oO0.OooOoO0(this.OooO00o.getWindow());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2247o0000OOO)) {
            return false;
        }
        C2247o0000OOO c2247o0000OOO = (C2247o0000OOO) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.OooO00o;
        if (accessibilityNodeInfo == null) {
            if (c2247o0000OOO.OooO00o != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(c2247o0000OOO.OooO00o)) {
            return false;
        }
        return this.OooO0OO == c2247o0000OOO.OooO0OO && this.OooO0O0 == c2247o0000OOO.OooO0O0;
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.OooO00o;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public void o000(@InterfaceC0711Ka CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 34) {
            C2248OooO0Oo.OooO(this.OooO00o, charSequence);
        } else {
            this.OooO00o.getExtras().putCharSequence(OooOOOo, charSequence);
        }
    }

    public boolean o00000() {
        return Build.VERSION.SDK_INT >= 28 ? this.OooO00o.isScreenReaderFocusable() : OooOOo(1);
    }

    public boolean o000000() {
        return this.OooO00o.isLongClickable();
    }

    public boolean o000000O() {
        return this.OooO00o.isMultiLine();
    }

    public boolean o000000o() {
        return this.OooO00o.isPassword();
    }

    public boolean o00000O() {
        return this.OooO00o.isSelected();
    }

    public boolean o00000O0() {
        return this.OooO00o.isScrollable();
    }

    public boolean o00000OO() {
        return Build.VERSION.SDK_INT >= 26 ? this.OooO00o.isShowingHintText() : OooOOo(4);
    }

    public boolean o00000Oo() {
        return Build.VERSION.SDK_INT >= 29 ? this.OooO00o.isTextEntryKey() : OooOOo(8);
    }

    public boolean o00000o0() {
        return Build.VERSION.SDK_INT >= 33 ? OooO0OO.OooO0oo(this.OooO00o) : OooOOo(8388608);
    }

    public boolean o0000O(View view) {
        return this.OooO00o.removeChild(view);
    }

    public boolean o0000O0O() {
        return this.OooO00o.refresh();
    }

    public final void o0000OO(View view) {
        SparseArray<WeakReference<ClickableSpan>> sparseArrayOoooOo0 = OoooOo0(view);
        if (sparseArrayOoooOo0 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < sparseArrayOoooOo0.size(); i++) {
                if (sparseArrayOoooOo0.valueAt(i).get() == null) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                sparseArrayOoooOo0.remove(((Integer) arrayList.get(i2)).intValue());
            }
        }
    }

    public boolean o0000OO0(View view, int i) {
        return this.OooO00o.removeChild(view, i);
    }

    public void o0000OOO(boolean z) {
        if (Build.VERSION.SDK_INT >= 34) {
            C2248OooO0Oo.OooO0oO(this.OooO00o, z);
        } else {
            o0000Oo(64, z);
        }
    }

    public void o0000OOo(boolean z) {
        this.OooO00o.setAccessibilityFocused(z);
    }

    public final void o0000Oo(int i, boolean z) {
        Bundle bundleOooo00o = Oooo00o();
        if (bundleOooo00o != null) {
            int i2 = bundleOooo00o.getInt(OooO0oo, 0) & (~i);
            if (!z) {
                i = 0;
            }
            bundleOooo00o.putInt(OooO0oo, i | i2);
        }
    }

    public void o0000Oo0(@InterfaceC1485da List<String> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.OooO00o.setAvailableExtraData(list);
        }
    }

    @Deprecated
    public void o0000OoO(Rect rect) {
        this.OooO00o.setBoundsInParent(rect);
    }

    public boolean o0000Ooo() {
        return this.OooO00o.isVisibleToUser();
    }

    public void o0000o(boolean z) {
        this.OooO00o.setCheckable(z);
    }

    public void o0000o0(Rect rect) {
        this.OooO00o.setBoundsInScreen(rect);
    }

    public void o0000o0O(@InterfaceC1485da Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            C2248OooO0Oo.OooO0oo(this.OooO00o, rect);
        } else {
            this.OooO00o.getExtras().putParcelable(OooOOo0, rect);
        }
    }

    public void o0000o0o(boolean z) {
        this.OooO00o.setCanOpenPopup(z);
    }

    public boolean o0000oO(int i, Bundle bundle) {
        return this.OooO00o.performAction(i, bundle);
    }

    public void o0000oO0(boolean z) {
        this.OooO00o.setChecked(z);
    }

    public void o0000oOO(CharSequence charSequence) {
        this.OooO00o.setClassName(charSequence);
    }

    public void o0000oOo(boolean z) {
        this.OooO00o.setClickable(z);
    }

    public boolean o0000oo(int i) {
        return this.OooO00o.performAction(i);
    }

    public void o0000oo0(Object obj) {
        this.OooO00o.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((OooO0o) obj).OooO00o);
    }

    public void o0000ooO(Object obj) {
        this.OooO00o.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((C2250OooO0oO) obj).OooO00o);
    }

    public void o000O(View view) {
        this.OooO00o.setLabelFor(view);
    }

    public void o000O0(boolean z) {
        this.OooO00o.setFocusable(z);
    }

    public void o000O00(boolean z) {
        this.OooO00o.setEnabled(z);
    }

    public void o000O000(CharSequence charSequence) {
        this.OooO00o.setContentDescription(charSequence);
    }

    public void o000O00O(CharSequence charSequence) {
        this.OooO00o.setError(charSequence);
    }

    public void o000O0O(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.OooO00o.setDrawingOrder(i);
        }
    }

    public void o000O0O0(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.OooO00o.setHeading(z);
        } else {
            o0000Oo(2, z);
        }
    }

    public void o000O0Oo(boolean z) {
        this.OooO00o.setFocused(z);
    }

    public void o000O0o(boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.OooO00o.setContextClickable(z);
        }
    }

    public void o000O0o0(@InterfaceC0711Ka CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.OooO00o.setHintText(charSequence);
        } else {
            this.OooO00o.getExtras().putCharSequence(OooO0oO, charSequence);
        }
    }

    public void o000O0oO(boolean z) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.OooO00o.setImportantForAccessibility(z);
        }
    }

    public void o000O0oo(int i) {
        this.OooO00o.setInputType(i);
    }

    public boolean o000OO(OooO00o oooO00o) {
        return this.OooO00o.removeAction((AccessibilityNodeInfo.AccessibilityAction) oooO00o.OooO00o);
    }

    public void o000OO00(View view, int i) {
        this.OooO00o.setLabelFor(view, i);
    }

    public void o000OO0O(boolean z) {
        o0000Oo(67108864, z);
    }

    public void o000OO0o(View view, int i) {
        this.OooO00o.setLabeledBy(view, i);
    }

    public void o000OOO(int i) {
        this.OooO00o.setLiveRegion(i);
    }

    public boolean o000OOo() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.OooO00o.isImportantForAccessibility();
        }
        return true;
    }

    public void o000OOo0(boolean z) {
        this.OooO00o.setLongClickable(z);
    }

    public void o000OOoO(int i) {
        this.OooO00o.setMaxTextLength(i);
    }

    public void o000Oo(CharSequence charSequence) {
        this.OooO00o.setPackageName(charSequence);
    }

    public void o000Oo0(boolean z) {
        this.OooO00o.setEditable(z);
    }

    public void o000Oo00(long j) {
        if (Build.VERSION.SDK_INT >= 34) {
            C2248OooO0Oo.OooOO0(this.OooO00o, j);
        } else {
            this.OooO00o.getExtras().putLong(OooOOo, j);
        }
    }

    public void o000Oo0O(int i) {
        this.OooO00o.setMovementGranularities(i);
    }

    public void o000Oo0o(boolean z) {
        this.OooO00o.setMultiLine(z);
    }

    public void o000OoO(boolean z) {
        this.OooO00o.setContentInvalid(z);
    }

    public void o000OoOO(@InterfaceC0711Ka CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.OooO00o.setPaneTitle(charSequence);
        } else {
            this.OooO00o.getExtras().putCharSequence(OooO0o0, charSequence);
        }
    }

    public void o000OoOo(View view) {
        this.OooO0O0 = -1;
        this.OooO00o.setParent(view);
    }

    public void o000Ooo(boolean z) {
        this.OooO00o.setDismissable(z);
    }

    public void o000Ooo0(View view, int i) {
        this.OooO0O0 = i;
        this.OooO00o.setParent(view, i);
    }

    public void o000OooO(boolean z) {
        this.OooO00o.setPassword(z);
    }

    public void o000Oooo(@InterfaceC1485da View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 34) {
            C2248OooO0Oo.OooOO0O(this.OooO00o, view, z);
        }
    }

    @SuppressLint({"GetterSetterNames"})
    public void o000o00(boolean z) {
        if (Build.VERSION.SDK_INT >= 34) {
            C2248OooO0Oo.OooOO0o(this.OooO00o, z);
        } else {
            o0000Oo(32, z);
        }
    }

    public void o000o000(C2251OooO0oo c2251OooO0oo) {
        this.OooO00o.setRangeInfo((AccessibilityNodeInfo.RangeInfo) c2251OooO0oo.OooO00o);
    }

    public void o000o00O(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooO00o.getExtras().putCharSequence(OooO0Oo, charSequence);
    }

    public void o000o00o(boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.OooO00o.setScreenReaderFocusable(z);
        } else {
            o0000Oo(1, z);
        }
    }

    public void o000o0O(boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.OooO00o.setShowingHintText(z);
        } else {
            o0000Oo(4, z);
        }
    }

    public void o000o0O0(boolean z) {
        this.OooO00o.setSelected(z);
    }

    public void o000o0OO(View view) {
        this.OooO0OO = -1;
        this.OooO00o.setSource(view);
    }

    public void o000o0Oo(View view, int i) {
        this.OooO0OO = i;
        this.OooO00o.setSource(view, i);
    }

    public void o000o0o(CharSequence charSequence) {
        this.OooO00o.setText(charSequence);
    }

    public void o000o0o0(@InterfaceC0711Ka CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            OooO0O0.OooO0OO(this.OooO00o, charSequence);
        } else {
            this.OooO00o.getExtras().putCharSequence(OooOOO, charSequence);
        }
    }

    public void o000o0oO(boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.OooO00o.setTextEntryKey(z);
        } else {
            o0000Oo(8, z);
        }
    }

    public void o000o0oo(boolean z) {
        if (Build.VERSION.SDK_INT >= 33) {
            OooO0OO.OooO(this.OooO00o, z);
        } else {
            o0000Oo(8388608, z);
        }
    }

    @InterfaceC0711Ka
    public C2247o0000OOO o000oOoO(int i) {
        return Build.VERSION.SDK_INT >= 33 ? OooO0OO.OooO0o(this.OooO00o, i) : OoooOO0();
    }

    public void o000oOoo(int i, int i2) {
        this.OooO00o.setTextSelection(i, i2);
    }

    public void o000oo(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.OooO00o.setTraversalBefore(view);
        }
    }

    public void o000oo0(@InterfaceC1485da OooO oooO) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.OooO00o.setTouchDelegateInfo(oooO.OooO00o);
        }
    }

    public void o000oo00(@InterfaceC0711Ka CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.OooO00o.setTooltipText(charSequence);
        } else {
            this.OooO00o.getExtras().putCharSequence(OooO0o, charSequence);
        }
    }

    public void o000oo0O(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.OooO00o.setTraversalAfter(view);
        }
    }

    public void o000oo0o(View view, int i) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.OooO00o.setTraversalAfter(view, i);
        }
    }

    public void o000ooO(@InterfaceC0711Ka String str) {
        if (Build.VERSION.SDK_INT >= 33) {
            OooO0OO.OooOO0(this.OooO00o, str);
        } else {
            this.OooO00o.getExtras().putString(OooOOOO, str);
        }
    }

    public void o000ooO0(View view, int i) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.OooO00o.setTraversalBefore(view, i);
        }
    }

    public void o000ooOO(String str) {
        this.OooO00o.setViewIdResourceName(str);
    }

    public AccessibilityNodeInfo o000ooo() {
        return this.OooO00o;
    }

    public void o000ooo0(boolean z) {
        this.OooO00o.setVisibleToUser(z);
    }

    public final boolean o00O0O() {
        return !OooO(OooOO0).isEmpty();
    }

    public final int o00Oo0(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i = 0; i < sparseArray.size(); i++) {
                if (clickableSpan.equals(sparseArray.valueAt(i).get())) {
                    return sparseArray.keyAt(i);
                }
            }
        }
        int i2 = o000OOo;
        o000OOo = i2 + 1;
        return i2;
    }

    public boolean o00Ooo() {
        return Build.VERSION.SDK_INT >= 34 ? C2248OooO0Oo.OooO0o(this.OooO00o) : OooOOo(64);
    }

    public boolean o00o0O() {
        return this.OooO00o.isAccessibilityFocused();
    }

    public boolean o00oO0O() {
        return this.OooO00o.isContentInvalid();
    }

    public boolean o00oO0o() {
        return this.OooO00o.isClickable();
    }

    public boolean o00ooo() {
        return this.OooO00o.isCheckable();
    }

    public boolean o0O0O00() {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.OooO00o.isHeading();
        }
        if (OooOOo(2)) {
            return true;
        }
        C2250OooO0oO c2250OooO0oOOooOoo0 = OooOoo0();
        return c2250OooO0oOOooOoo0 != null && c2250OooO0oOOooOoo0.OooO0oO();
    }

    public boolean o0OO00O() {
        return this.OooO00o.isFocused();
    }

    public boolean o0OOO0o() {
        return this.OooO00o.isEnabled();
    }

    public boolean o0Oo0oo() {
        return this.OooO00o.isFocusable();
    }

    public void o0OoO0o(View view) {
        this.OooO00o.setLabeledBy(view);
    }

    public int o0OoOo0() {
        return this.OooO00o.getWindowId();
    }

    public boolean o0ooOO0() {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.OooO00o.isContextClickable();
        }
        return false;
    }

    public boolean o0ooOOo() {
        return this.OooO00o.isDismissable();
    }

    public boolean o0ooOoO() {
        return this.OooO00o.isEditable();
    }

    public boolean oo000o() {
        return this.OooO00o.isChecked();
    }

    public boolean oo0o0Oo() {
        return OooOOo(67108864);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public boolean ooOO() {
        return Build.VERSION.SDK_INT >= 34 ? C2248OooO0Oo.OooO0o0(this.OooO00o) : OooOOo(32);
    }

    public void oooo00o(boolean z) {
        this.OooO00o.setScrollable(z);
    }

    @InterfaceC1485da
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        OooOOoo(rect);
        sb.append("; boundsInParent: " + rect);
        OooOo00(rect);
        sb.append("; boundsInScreen: " + rect);
        OooOo0(rect);
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(OoooO0O());
        sb.append("; className: ");
        sb.append(OooOoO0());
        sb.append("; text: ");
        sb.append(OoooOoo());
        sb.append("; error: ");
        sb.append(Oooo000());
        sb.append("; maxTextLength: ");
        sb.append(Oooo0oo());
        sb.append("; stateDescription: ");
        sb.append(OoooOoO());
        sb.append("; contentDescription: ");
        sb.append(OooOooO());
        sb.append("; tooltipText: ");
        sb.append(OooooO0());
        sb.append("; viewIdResName: ");
        sb.append(OoooooO());
        sb.append("; uniqueId: ");
        sb.append(Oooooo());
        sb.append("; checkable: ");
        sb.append(o00ooo());
        sb.append("; checked: ");
        sb.append(oo000o());
        sb.append("; focusable: ");
        sb.append(o0Oo0oo());
        sb.append("; focused: ");
        sb.append(o0OO00O());
        sb.append("; selected: ");
        sb.append(o00000O());
        sb.append("; clickable: ");
        sb.append(o00oO0o());
        sb.append("; longClickable: ");
        sb.append(o000000());
        sb.append("; contextClickable: ");
        sb.append(o0ooOO0());
        sb.append("; enabled: ");
        sb.append(o0OOO0o());
        sb.append("; password: ");
        sb.append(o000000o());
        sb.append("; scrollable: " + o00000O0());
        sb.append("; containerTitle: ");
        sb.append(OooOoo());
        sb.append("; granularScrollingSupported: ");
        sb.append(oo0o0Oo());
        sb.append("; importantForAccessibility: ");
        sb.append(o000OOo());
        sb.append("; visible: ");
        sb.append(o0000Ooo());
        sb.append("; isTextSelectable: ");
        sb.append(o00000o0());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(o00Ooo());
        sb.append("; [");
        List<OooO00o> listOooOOO = OooOOO();
        for (int i = 0; i < listOooOOO.size(); i++) {
            OooO00o oooO00o = listOooOOO.get(i);
            String strOooOOOO = OooOOOO(oooO00o.OooO0O0());
            if (strOooOOOO.equals("ACTION_UNKNOWN") && oooO00o.OooO0OO() != null) {
                strOooOOOO = oooO00o.OooO0OO().toString();
            }
            sb.append(strOooOOOO);
            if (i != listOooOOO.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Deprecated
    public C2247o0000OOO(Object obj) {
        this.OooO00o = (AccessibilityNodeInfo) obj;
    }

    @Deprecated
    public void o0000O0() {
    }
}
