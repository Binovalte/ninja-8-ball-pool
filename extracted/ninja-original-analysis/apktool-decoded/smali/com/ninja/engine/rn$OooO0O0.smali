.class public final Lcom/ninja/engine/rn$OooO0O0;
.super Landroid/graphics/drawable/Drawable$ConstantState;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/rn;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/j5;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0O0:Z


# direct methods
.method public constructor <init>(Lcom/ninja/engine/j5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/rn$OooO0O0;->OooO00o:Lcom/ninja/engine/j5;

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/ninja/engine/rn$OooO0O0;->OooO0O0:Z

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/rn$OooO0O0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/rn$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    iget-object v0, p1, Lcom/ninja/engine/rn$OooO0O0;->OooO00o:Lcom/ninja/engine/j5;

    invoke-virtual {v0}, Lcom/ninja/engine/j5;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/j5;

    iput-object v0, p0, Lcom/ninja/engine/rn$OooO0O0;->OooO00o:Lcom/ninja/engine/j5;

    iget-boolean p1, p1, Lcom/ninja/engine/rn$OooO0O0;->OooO0O0:Z

    iput-boolean p1, p0, Lcom/ninja/engine/rn$OooO0O0;->OooO0O0:Z

    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/rn;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/rn;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/rn$OooO0O0;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/ninja/engine/rn$OooO0O0;-><init>(Lcom/ninja/engine/rn$OooO0O0;)V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/rn;-><init>(Lcom/ninja/engine/rn$OooO0O0;Lcom/ninja/engine/rn$OooO00o;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public getChangingConfigurations()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public bridge synthetic newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/rn$OooO0O0;->OooO00o()Lcom/ninja/engine/rn;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
