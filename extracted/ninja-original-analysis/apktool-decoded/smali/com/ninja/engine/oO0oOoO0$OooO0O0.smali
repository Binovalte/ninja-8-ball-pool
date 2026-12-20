.class public final Lcom/ninja/engine/oO0oOoO0$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO0oOo0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO0oOoO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oO0oOo0<",
        "TData;>;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Ljava/lang/String;

.field public OooOo0:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TData;"
        }
    .end annotation
.end field

.field public final OooOo00:Lcom/ninja/engine/oO0oOoO0$OooO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oO0oOoO0$OooO00o<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/ninja/engine/oO0oOoO0$OooO00o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/oO0oOoO0$OooO00o<",
            "TData;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oO0oOoO0$OooO0O0;->OooOOoo:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/oO0oOoO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO0oOoO0$OooO00o;

    .line 7
    .line 8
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
            "TData;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oOoO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO0oOoO0$OooO00o;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oO0oOoO0$OooO00o;->OooO00o()Ljava/lang/Class;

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
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/oO0oOoO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO0oOoO0$OooO00o;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oO0oOoO0$OooO0O0;->OooOo0:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/ninja/engine/oO0oOoO0$OooO00o;->OooO0O0(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    :catch_0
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
    .locals 1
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
            "-TData;>;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object p1, p0, Lcom/ninja/engine/oO0oOoO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO0oOoO0$OooO00o;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/oO0oOoO0$OooO0O0;->OooOOoo:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {p1, v0}, Lcom/ninja/engine/oO0oOoO0$OooO00o;->OooO0OO(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/ninja/engine/oO0oOoO0$OooO0O0;->OooOo0:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-interface {p2, p1}, Lcom/ninja/engine/oO0oOo0$OooO00o;->OooO0o0(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception p1

    .line 16
    invoke-interface {p2, p1}, Lcom/ninja/engine/oO0oOo0$OooO00o;->OooO0OO(Ljava/lang/Exception;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method

.method public cancel()V
    .locals 0

    .line 1
    return-void
.end method
