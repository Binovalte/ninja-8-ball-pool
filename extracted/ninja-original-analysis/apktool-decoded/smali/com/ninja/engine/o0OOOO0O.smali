.class public abstract Lcom/ninja/engine/o0OOOO0O;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0OOOO0O$OooO00o;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO0OO(Z)V
    .locals 0

    .line 1
    sput-boolean p0, Lcom/ninja/engine/O0oOOOO;->OooO0Oo:Z

    .line 2
    .line 3
    return-void
.end method

.method public static OooO0Oo(Lcom/ninja/engine/O0O000O;)Lcom/ninja/engine/o0OOOO0O;
    .locals 2
    .param p0    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/ninja/engine/O0O000O;",
            ":",
            "Lcom/ninja/engine/GG;",
            ">(TT;)",
            "Lcom/ninja/engine/o0OOOO0O;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/O0oOOOO;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    check-cast v1, Lcom/ninja/engine/GG;

    .line 5
    .line 6
    invoke-interface {v1}, Lcom/ninja/engine/GG;->OooOo00()Lcom/ninja/engine/FG;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/O0oOOOO;-><init>(Lcom/ninja/engine/O0O000O;Lcom/ninja/engine/FG;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method


# virtual methods
.method public abstract OooO(ILandroid/os/Bundle;Lcom/ninja/engine/o0OOOO0O$OooO00o;)Lcom/ninja/engine/o0ooOO00;
    .param p2    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o0OOOO0O$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D:",
            "Ljava/lang/Object;",
            ">(I",
            "Landroid/os/Bundle;",
            "Lcom/ninja/engine/o0OOOO0O$OooO00o<",
            "TD;>;)",
            "Lcom/ninja/engine/o0ooOO00<",
            "TD;>;"
        }
    .end annotation
.end method

.method public abstract OooO00o(I)V
    .annotation build Lcom/ninja/engine/t0;
    .end annotation
.end method

.method public abstract OooO0O0(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public OooO0o()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public abstract OooO0o0(I)Lcom/ninja/engine/o0ooOO00;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D:",
            "Ljava/lang/Object;",
            ">(I)",
            "Lcom/ninja/engine/o0ooOO00<",
            "TD;>;"
        }
    .end annotation
.end method

.method public abstract OooO0oO(ILandroid/os/Bundle;Lcom/ninja/engine/o0OOOO0O$OooO00o;)Lcom/ninja/engine/o0ooOO00;
    .param p2    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o0OOOO0O$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D:",
            "Ljava/lang/Object;",
            ">(I",
            "Landroid/os/Bundle;",
            "Lcom/ninja/engine/o0OOOO0O$OooO00o<",
            "TD;>;)",
            "Lcom/ninja/engine/o0ooOO00<",
            "TD;>;"
        }
    .end annotation
.end method

.method public abstract OooO0oo()V
.end method
