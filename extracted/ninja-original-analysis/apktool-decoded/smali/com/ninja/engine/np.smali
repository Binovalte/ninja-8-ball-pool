.class public final synthetic Lcom/ninja/engine/np;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Fb;


# instance fields
.field public final synthetic OooO00o:Lcom/google/android/material/search/SearchView;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/search/SearchView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/np;->OooO00o:Lcom/google/android/material/search/SearchView;

    return-void
.end method


# virtual methods
.method public final OooO00o(Landroid/view/View;Lcom/ninja/engine/mJ;)Lcom/ninja/engine/mJ;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/np;->OooO00o:Lcom/google/android/material/search/SearchView;

    invoke-static {v0, p1, p2}, Lcom/google/android/material/search/SearchView;->OooOOOO(Lcom/google/android/material/search/SearchView;Landroid/view/View;Lcom/ninja/engine/mJ;)Lcom/ninja/engine/mJ;

    move-result-object p1

    return-object p1
.end method
