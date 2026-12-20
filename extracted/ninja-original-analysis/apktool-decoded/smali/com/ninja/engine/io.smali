.class public final Lcom/ninja/engine/io;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/io$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO0Oo:Lcom/ninja/engine/io$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# instance fields
.field public final OooO00o:Lcom/ninja/engine/jo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooO0O0:Landroidx/savedstate/OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public OooO0OO:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/io$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/io$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/io;->OooO0Oo:Lcom/ninja/engine/io$OooO00o;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/jo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/io;->OooO00o:Lcom/ninja/engine/jo;

    new-instance p1, Landroidx/savedstate/OooO00o;

    invoke-direct {p1}, Landroidx/savedstate/OooO00o;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/io;->OooO0O0:Landroidx/savedstate/OooO00o;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/jo;Lcom/ninja/engine/oOO000oo;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/io;-><init>(Lcom/ninja/engine/jo;)V

    return-void
.end method

.method public static final OooO00o(Lcom/ninja/engine/jo;)Lcom/ninja/engine/io;
    .locals 1
    .param p0    # Lcom/ninja/engine/jo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/io;->OooO0Oo:Lcom/ninja/engine/io$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/io$OooO00o;->OooO00o(Lcom/ninja/engine/jo;)Lcom/ninja/engine/io;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final OooO0O0()Landroidx/savedstate/OooO00o;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/io;->OooO0O0:Landroidx/savedstate/OooO00o;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0OO()V
    .locals 3
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/io;->OooO00o:Lcom/ninja/engine/jo;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/O0O000O;->OooO00o()Landroidx/lifecycle/OooO0oo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/lifecycle/OooO0oo;->OooO0O0()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo00:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    new-instance v1, Landroidx/savedstate/Recreator;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/ninja/engine/io;->OooO00o:Lcom/ninja/engine/jo;

    .line 18
    .line 19
    invoke-direct {v1, v2}, Landroidx/savedstate/Recreator;-><init>(Lcom/ninja/engine/jo;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooO0oo;->OooO00o(Lcom/ninja/engine/o0o0000O;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/ninja/engine/io;->OooO0O0:Landroidx/savedstate/OooO00o;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Landroidx/savedstate/OooO00o;->OooO0oO(Landroidx/lifecycle/OooO0oo;)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    iput-boolean v0, p0, Lcom/ninja/engine/io;->OooO0OO:Z

    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string v1, "Restarter must be created only during owner\'s initialization stage"

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0
.end method

.method public final OooO0Oo(Landroid/os/Bundle;)V
    .locals 3
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/io;->OooO0OO:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/io;->OooO0OO()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/io;->OooO00o:Lcom/ninja/engine/jo;

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/ninja/engine/O0O000O;->OooO00o()Landroidx/lifecycle/OooO0oo;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroidx/lifecycle/OooO0oo;->OooO0O0()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    sget-object v2, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0O:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooO0Oo(Landroidx/lifecycle/OooO0oo$OooO0O0;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    xor-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/ninja/engine/io;->OooO0O0:Landroidx/savedstate/OooO00o;

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Landroidx/savedstate/OooO00o;->OooO0oo(Landroid/os/Bundle;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v1, "performRestore cannot be called when owner is "

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Landroidx/lifecycle/OooO0oo;->OooO0O0()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v0
.end method

.method public final OooO0o0(Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const-string v0, "outBundle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/io;->OooO0O0:Landroidx/savedstate/OooO00o;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroidx/savedstate/OooO00o;->OooO(Landroid/os/Bundle;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
