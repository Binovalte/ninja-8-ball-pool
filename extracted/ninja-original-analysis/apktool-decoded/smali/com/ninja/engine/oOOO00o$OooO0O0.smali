.class public final Lcom/ninja/engine/oOOO00o$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOOO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oOOO00o$OooO0O0$OooO00o;
    }
.end annotation


# instance fields
.field public final OooO00o:Landroid/view/Display$Mode;

.field public final OooO0O0:Landroid/graphics/Point;

.field public final OooO0OO:Z


# direct methods
.method public constructor <init>(Landroid/graphics/Point;)V
    .locals 1
    .param p1    # Landroid/graphics/Point;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "physicalSize == null"

    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Lcom/ninja/engine/oOOO00o$OooO0O0;->OooO0O0:Landroid/graphics/Point;

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/ninja/engine/oOOO00o$OooO0O0;->OooO00o:Landroid/view/Display$Mode;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/ninja/engine/oOOO00o$OooO0O0;->OooO0OO:Z

    return-void
.end method

.method public constructor <init>(Landroid/view/Display$Mode;Landroid/graphics/Point;)V
    .locals 1
    .param p1    # Landroid/view/Display$Mode;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Point;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "mode == null, can\'t wrap a null reference"

    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "physicalSize == null"

    invoke-static {p2, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p2, p0, Lcom/ninja/engine/oOOO00o$OooO0O0;->OooO0O0:Landroid/graphics/Point;

    iput-object p1, p0, Lcom/ninja/engine/oOOO00o$OooO0O0;->OooO00o:Landroid/view/Display$Mode;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/ninja/engine/oOOO00o$OooO0O0;->OooO0OO:Z

    return-void
.end method

.method public constructor <init>(Landroid/view/Display$Mode;Z)V
    .locals 3
    .param p1    # Landroid/view/Display$Mode;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "mode == null, can\'t wrap a null reference"

    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Landroid/graphics/Point;

    invoke-static {p1}, Lcom/ninja/engine/oOOO00o$OooO0O0$OooO00o;->OooO0O0(Landroid/view/Display$Mode;)I

    move-result v1

    invoke-static {p1}, Lcom/ninja/engine/oOOO00o$OooO0O0$OooO00o;->OooO00o(Landroid/view/Display$Mode;)I

    move-result v2

    invoke-direct {v0, v1, v2}, Landroid/graphics/Point;-><init>(II)V

    iput-object v0, p0, Lcom/ninja/engine/oOOO00o$OooO0O0;->OooO0O0:Landroid/graphics/Point;

    iput-object p1, p0, Lcom/ninja/engine/oOOO00o$OooO0O0;->OooO00o:Landroid/view/Display$Mode;

    iput-boolean p2, p0, Lcom/ninja/engine/oOOO00o$OooO0O0;->OooO0OO:Z

    return-void
.end method


# virtual methods
.method public OooO00o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOO00o$OooO0O0;->OooO0O0:Landroid/graphics/Point;

    .line 2
    .line 3
    iget v0, v0, Landroid/graphics/Point;->y:I

    .line 4
    .line 5
    return v0
.end method

.method public OooO0O0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOO00o$OooO0O0;->OooO0O0:Landroid/graphics/Point;

    .line 2
    .line 3
    iget v0, v0, Landroid/graphics/Point;->x:I

    .line 4
    .line 5
    return v0
.end method

.method public OooO0OO()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOOO00o$OooO0O0;->OooO0OO:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooO0Oo()Landroid/view/Display$Mode;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOO00o$OooO0O0;->OooO00o:Landroid/view/Display$Mode;

    .line 2
    .line 3
    return-object v0
.end method
