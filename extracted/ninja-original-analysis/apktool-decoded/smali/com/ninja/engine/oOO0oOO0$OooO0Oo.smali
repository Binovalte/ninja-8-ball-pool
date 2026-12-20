.class public final Lcom/ninja/engine/oOO0oOO0$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO0oOo0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOO0oOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0Oo"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<DataT:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oO0oOo0<",
        "TDataT;>;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Landroid/content/res/Resources$Theme;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooOo0:Lcom/ninja/engine/oOO0oOO0$OooO0o0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOO0oOO0$OooO0o0<",
            "TDataT;>;"
        }
    .end annotation
.end field

.field public final OooOo00:Landroid/content/res/Resources;

.field public final OooOo0O:I

.field public OooOo0o:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TDataT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;Lcom/ninja/engine/oOO0oOO0$OooO0o0;I)V
    .locals 0
    .param p1    # Landroid/content/res/Resources$Theme;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/res/Resources$Theme;",
            "Landroid/content/res/Resources;",
            "Lcom/ninja/engine/oOO0oOO0$OooO0o0<",
            "TDataT;>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oOO0oOO0$OooO0Oo;->OooOOoo:Landroid/content/res/Resources$Theme;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/oOO0oOO0$OooO0Oo;->OooOo00:Landroid/content/res/Resources;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/oOO0oOO0$OooO0Oo;->OooOo0:Lcom/ninja/engine/oOO0oOO0$OooO0o0;

    .line 9
    .line 10
    iput p4, p0, Lcom/ninja/engine/oOO0oOO0$OooO0Oo;->OooOo0O:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public OooO00o()Ljava/lang/Class;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TDataT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0oOO0$OooO0Oo;->OooOo0:Lcom/ninja/engine/oOO0oOO0$OooO0o0;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO0oOO0$OooO0o0;->OooO00o()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0O0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0oOO0$OooO0Oo;->OooOo0o:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/oOO0oOO0$OooO0Oo;->OooOo0:Lcom/ninja/engine/oOO0oOO0$OooO0o0;

    .line 6
    .line 7
    invoke-interface {v1, v0}, Lcom/ninja/engine/oOO0oOO0$OooO0o0;->OooO0O0(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    :catch_0
    :cond_0
    return-void
.end method

.method public OooO0Oo()Lcom/ninja/engine/oO0oOo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oOo;->OooOOoo:Lcom/ninja/engine/oO0oOo;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o(Lcom/ninja/engine/Gh;Lcom/ninja/engine/oO0oOo0$OooO00o;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/Gh;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0oOo0$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Gh;",
            "Lcom/ninja/engine/oO0oOo0$OooO00o<",
            "-TDataT;>;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object p1, p0, Lcom/ninja/engine/oOO0oOO0$OooO0Oo;->OooOo0:Lcom/ninja/engine/oOO0oOO0$OooO0o0;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/oOO0oOO0$OooO0Oo;->OooOOoo:Landroid/content/res/Resources$Theme;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/ninja/engine/oOO0oOO0$OooO0Oo;->OooOo00:Landroid/content/res/Resources;

    .line 6
    .line 7
    iget v2, p0, Lcom/ninja/engine/oOO0oOO0$OooO0Oo;->OooOo0O:I

    .line 8
    .line 9
    invoke-interface {p1, v0, v1, v2}, Lcom/ninja/engine/oOO0oOO0$OooO0o0;->OooO0OO(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/ninja/engine/oOO0oOO0$OooO0Oo;->OooOo0o:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-interface {p2, p1}, Lcom/ninja/engine/oO0oOo0$OooO00o;->OooO0o0(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception p1

    .line 20
    invoke-interface {p2, p1}, Lcom/ninja/engine/oO0oOo0$OooO00o;->OooO0OO(Ljava/lang/Exception;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public cancel()V
    .locals 0

    .line 1
    return-void
.end method
