.class public final synthetic Lcom/ninja/engine/kp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Fb;


# instance fields
.field public final synthetic OooO00o:Landroid/view/ViewGroup$MarginLayoutParams;

.field public final synthetic OooO0O0:I

.field public final synthetic OooO0OO:I


# direct methods
.method public synthetic constructor <init>(Landroid/view/ViewGroup$MarginLayoutParams;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/kp;->OooO00o:Landroid/view/ViewGroup$MarginLayoutParams;

    iput p2, p0, Lcom/ninja/engine/kp;->OooO0O0:I

    iput p3, p0, Lcom/ninja/engine/kp;->OooO0OO:I

    return-void
.end method


# virtual methods
.method public final OooO00o(Landroid/view/View;Lcom/ninja/engine/mJ;)Lcom/ninja/engine/mJ;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/kp;->OooO00o:Landroid/view/ViewGroup$MarginLayoutParams;

    iget v1, p0, Lcom/ninja/engine/kp;->OooO0O0:I

    iget v2, p0, Lcom/ninja/engine/kp;->OooO0OO:I

    invoke-static {v0, v1, v2, p1, p2}, Lcom/google/android/material/search/SearchView;->OooO(Landroid/view/ViewGroup$MarginLayoutParams;IILandroid/view/View;Lcom/ninja/engine/mJ;)Lcom/ninja/engine/mJ;

    move-result-object p1

    return-object p1
.end method
