.class public Lcom/google/android/material/search/SearchBar$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/search/SearchBar;->o00000OO()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/google/android/material/search/SearchBar;


# direct methods
.method public constructor <init>(Lcom/google/android/material/search/SearchBar;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/search/SearchBar$OooO00o;->OooOOoo:Lcom/google/android/material/search/SearchBar;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lcom/google/android/material/search/SearchBar$OooO00o;->OooOOoo:Lcom/google/android/material/search/SearchBar;

    invoke-static {p1}, Lcom/google/android/material/search/SearchBar;->Ooooo0o(Lcom/google/android/material/search/SearchBar;)Landroid/view/accessibility/AccessibilityManager;

    move-result-object p1

    iget-object v0, p0, Lcom/google/android/material/search/SearchBar$OooO00o;->OooOOoo:Lcom/google/android/material/search/SearchBar;

    invoke-static {v0}, Lcom/google/android/material/search/SearchBar;->OooooO0(Lcom/google/android/material/search/SearchBar;)Lcom/ninja/engine/OoooOoO$OooO0o0;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/ninja/engine/OoooOoO;->OooO0O0(Landroid/view/accessibility/AccessibilityManager;Lcom/ninja/engine/OoooOoO$OooO0o0;)Z

    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lcom/google/android/material/search/SearchBar$OooO00o;->OooOOoo:Lcom/google/android/material/search/SearchBar;

    invoke-static {p1}, Lcom/google/android/material/search/SearchBar;->Ooooo0o(Lcom/google/android/material/search/SearchBar;)Landroid/view/accessibility/AccessibilityManager;

    move-result-object p1

    iget-object v0, p0, Lcom/google/android/material/search/SearchBar$OooO00o;->OooOOoo:Lcom/google/android/material/search/SearchBar;

    invoke-static {v0}, Lcom/google/android/material/search/SearchBar;->OooooO0(Lcom/google/android/material/search/SearchBar;)Lcom/ninja/engine/OoooOoO$OooO0o0;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/ninja/engine/OoooOoO;->OooO0oo(Landroid/view/accessibility/AccessibilityManager;Lcom/ninja/engine/OoooOoO$OooO0o0;)Z

    return-void
.end method
