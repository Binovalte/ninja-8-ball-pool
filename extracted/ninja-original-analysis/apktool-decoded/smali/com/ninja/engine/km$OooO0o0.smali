.class public Lcom/ninja/engine/km$OooO0o0;
.super Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/km;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o0"
.end annotation


# instance fields
.field public Oooo0:Landroid/widget/TextView;

.field public Oooo0O0:Landroid/widget/ImageView;

.field public Oooo0OO:Landroid/widget/TextView;

.field public Oooo0o0:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;-><init>(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    sget v0, Lcom/ninja/engine/Yi$OooO0o;->o0000O0O:I

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/widget/TextView;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/ninja/engine/km$OooO0o0;->Oooo0:Landroid/widget/TextView;

    .line 13
    .line 14
    sget v0, Lcom/ninja/engine/Yi$OooO0o;->o0000oO:I

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/widget/ImageView;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/ninja/engine/km$OooO0o0;->Oooo0O0:Landroid/widget/ImageView;

    .line 23
    .line 24
    sget v0, Lcom/ninja/engine/Yi$OooO0o;->o000OO:I

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/TextView;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/ninja/engine/km$OooO0o0;->Oooo0OO:Landroid/widget/TextView;

    .line 33
    .line 34
    sget v0, Lcom/ninja/engine/Yi$OooO0o;->o0000O0:I

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Landroid/widget/ImageView;

    .line 41
    .line 42
    iput-object p1, p0, Lcom/ninja/engine/km$OooO0o0;->Oooo0o0:Landroid/widget/ImageView;

    .line 43
    .line 44
    return-void
.end method
