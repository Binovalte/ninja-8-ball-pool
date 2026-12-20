.class public Landroidx/recyclerview/widget/OooOooO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooOooO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# static fields
.field public static final OooO:I = 0xc

.field public static final OooO0Oo:I = 0x1

.field public static final OooO0o:I = 0x4

.field public static final OooO0o0:I = 0x2

.field public static final OooO0oO:I = 0x8

.field public static final OooO0oo:I = 0x3

.field public static final OooOO0:I = 0xe

.field public static OooOO0O:Lcom/ninja/engine/Ag$OooO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Ag$OooO00o<",
            "Landroidx/recyclerview/widget/OooOooO$OooO00o;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public OooO00o:I

.field public OooO0O0:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ninja/engine/Ag$OooO0O0;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, Lcom/ninja/engine/Ag$OooO0O0;-><init>(I)V

    sput-object v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooOO0O:Lcom/ninja/engine/Ag$OooO00o;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static OooO00o()V
    .locals 1

    .line 1
    :goto_0
    sget-object v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooOO0O:Lcom/ninja/engine/Ag$OooO00o;

    invoke-interface {v0}, Lcom/ninja/engine/Ag$OooO00o;->OooO0O0()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static OooO0O0()Landroidx/recyclerview/widget/OooOooO$OooO00o;
    .locals 1

    .line 1
    sget-object v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooOO0O:Lcom/ninja/engine/Ag$OooO00o;

    invoke-interface {v0}, Lcom/ninja/engine/Ag$OooO00o;->OooO0O0()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;

    if-nez v0, :cond_0

    new-instance v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;

    invoke-direct {v0}, Landroidx/recyclerview/widget/OooOooO$OooO00o;-><init>()V

    :cond_0
    return-object v0
.end method

.method public static OooO0OO(Landroidx/recyclerview/widget/OooOooO$OooO00o;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    sget-object v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooOO0O:Lcom/ninja/engine/Ag$OooO00o;

    invoke-interface {v0, p0}, Lcom/ninja/engine/Ag$OooO00o;->OooO00o(Ljava/lang/Object;)Z

    return-void
.end method
