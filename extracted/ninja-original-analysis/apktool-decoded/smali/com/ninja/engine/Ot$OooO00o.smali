.class public Lcom/ninja/engine/Ot$OooO00o;
.super Landroidx/recyclerview/widget/OooOOOO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/Ot;->o000oo0O(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOooO;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOo:Lcom/ninja/engine/Ot;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Ot;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Ot$OooO00o;->OooOo:Lcom/ninja/engine/Ot;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/OooOOOO;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooOo0o(Landroid/util/DisplayMetrics;)F
    .locals 1

    .line 1
    iget p1, p1, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 2
    .line 3
    int-to-float p1, p1

    .line 4
    const/high16 v0, 0x42c80000    # 100.0f

    .line 5
    .line 6
    div-float/2addr v0, p1

    .line 7
    return v0
.end method
