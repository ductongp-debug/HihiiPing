package com.google.android.material.bottomnavigation;

// Decompiled from: Lcom/google/android/material/bottomnavigation/BottomNavigationPresenter;
public class BottomNavigationPresenter implements androidx.appcompat.view.menu.MenuPresenter {


    // --- Instance Fields ---
    private int id;
    private androidx.appcompat.view.menu.MenuBuilder menu;
    private com.google.android.material.bottomnavigation.BottomNavigationMenuView menuView;
    private boolean updateSuspended;

    public void BottomNavigationPresenter() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 0;
        v1.updateSuspended = v0; // boolean
        return;
    }

    public void method_38265() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        return v0;
    }

    public void method_38266() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        return v0;
    }

    public void method_38267() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_38268() {
        v1 = this;
        v0 = v1.id; // int
        return v0;
    }

    public void method_38269() {
        v1 = this;
        v2 = v7;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        return v0;
    }

    public void method_38270() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v1.menu = v3; // androidx.appcompat.view.menu.MenuBuilder
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.initialize(v0, v3);
        return;
    }

    public void method_38271() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    public void method_38272() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof com.google.android.material.bottomnavigation.BottomNavigationPresenter$SavedState) ? 1 : 0;
        if (v0 == null) goto L_0024;
        v0 = v2.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        v1 = v3;
        v1 = (com.google.android.material.bottomnavigation.BottomNavigationPresenter$SavedState) v0;
        v1 = v1.selectedItemId; // int
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.tryRestoreSelectedItemId(v0, v1);
        return;
    }

    public void method_38273() {
        v2 = this;
        v0 = new com.google.android.material.bottomnavigation.BottomNavigationPresenter$SavedState();
        v0 = /* new com.google.android.material.bottomnavigation.BottomNavigationPresenter$SavedState(); */ com.google.android.material.bottomnavigation.BottomNavigationPresenter$SavedState.<init>(v0);
        v1 = v2.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        // virtual: com.google.android.material.bottomnavigation.BottomNavigationMenuView.getSelectedItemId -> int
        result = com.google.android.material.bottomnavigation.BottomNavigationMenuView.getSelectedItemId(v1);
        v1 = result;
        v0.selectedItemId = v1; // int
        return v0;
    }

    public void method_38274() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

    public void method_38275() {
        v0 = this;
        v1 = v6;
        v0.menuView = v1; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        return;
    }

    public void method_38276() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_38277() {
        v0 = this;
        v1 = v6;
        v0.id = v1; // int
        return;
    }

    public void method_38278() {
        v0 = this;
        v1 = v6;
        v0.updateSuspended = v1; // boolean
        return;
    }

    public void method_38279() {
        v1 = this;
        v2 = v7;
        v0 = v1.updateSuspended; // boolean
        if (v0 == null) goto L_0012;
        return;
        if (v2 == null) goto L_0024;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.buildMenuView(v0);
        goto L_002e;
        v0 = v1.menuView; // com.google.android.material.bottomnavigation.BottomNavigationMenuView
        com.google.android.material.bottomnavigation.BottomNavigationMenuView.updateMenuView(v0);
        return;
    }

}
