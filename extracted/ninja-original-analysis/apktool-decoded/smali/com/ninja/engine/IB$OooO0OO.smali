.class public final Lcom/ninja/engine/IB$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/QB;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/IB;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0OO"
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/cC;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/cC<",
            "*>;"
        }
    .end annotation
.end field

.field public final OooOo0:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final OooOo00:Z

.field public final OooOo0O:Lcom/ninja/engine/oooOo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oooOo<",
            "*>;"
        }
    .end annotation
.end field

.field public final OooOo0o:Lcom/ninja/engine/oooOOOoO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oooOOOoO<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lcom/ninja/engine/cC;ZLjava/lang/Class;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/cC<",
            "*>;Z",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lcom/ninja/engine/oooOo;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, Lcom/ninja/engine/oooOo;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/IB$OooO0OO;->OooOo0O:Lcom/ninja/engine/oooOo;

    .line 15
    .line 16
    instance-of v2, p1, Lcom/ninja/engine/oooOOOoO;

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    move-object v1, p1

    .line 21
    check-cast v1, Lcom/ninja/engine/oooOOOoO;

    .line 22
    .line 23
    :cond_1
    iput-object v1, p0, Lcom/ninja/engine/IB$OooO0OO;->OooOo0o:Lcom/ninja/engine/oooOOOoO;

    .line 24
    .line 25
    if-nez v0, :cond_3

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    const/4 p1, 0x0

    .line 31
    goto :goto_2

    .line 32
    :cond_3
    :goto_1
    const/4 p1, 0x1

    .line 33
    :goto_2
    invoke-static {p1}, Lcom/ninja/engine/OooO00o;->OooO00o(Z)V

    .line 34
    .line 35
    .line 36
    iput-object p2, p0, Lcom/ninja/engine/IB$OooO0OO;->OooOOoo:Lcom/ninja/engine/cC;

    .line 37
    .line 38
    iput-boolean p3, p0, Lcom/ninja/engine/IB$OooO0OO;->OooOo00:Z

    .line 39
    .line 40
    iput-object p4, p0, Lcom/ninja/engine/IB$OooO0OO;->OooOo0:Ljava/lang/Class;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public OooO0OO(Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo0ooo0;",
            "Lcom/ninja/engine/cC<",
            "TT;>;)",
            "Lcom/ninja/engine/PB<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/IB$OooO0OO;->OooOOoo:Lcom/ninja/engine/cC;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0, p2}, Lcom/ninja/engine/cC;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/ninja/engine/IB$OooO0OO;->OooOo00:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/IB$OooO0OO;->OooOOoo:Lcom/ninja/engine/cC;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/cC;->OooO0oo()Ljava/lang/reflect/Type;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p2}, Lcom/ninja/engine/cC;->OooO0o()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-ne v0, v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 31
    goto :goto_1

    .line 32
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/IB$OooO0OO;->OooOo0:Ljava/lang/Class;

    .line 33
    .line 34
    invoke-virtual {p2}, Lcom/ninja/engine/cC;->OooO0o()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    :goto_1
    if-eqz v0, :cond_3

    .line 43
    .line 44
    new-instance v0, Lcom/ninja/engine/IB;

    .line 45
    .line 46
    iget-object v2, p0, Lcom/ninja/engine/IB$OooO0OO;->OooOo0O:Lcom/ninja/engine/oooOo;

    .line 47
    .line 48
    iget-object v3, p0, Lcom/ninja/engine/IB$OooO0OO;->OooOo0o:Lcom/ninja/engine/oooOOOoO;

    .line 49
    .line 50
    move-object v1, v0

    .line 51
    move-object v4, p1

    .line 52
    move-object v5, p2

    .line 53
    move-object v6, p0

    .line 54
    invoke-direct/range {v1 .. v6}, Lcom/ninja/engine/IB;-><init>(Lcom/ninja/engine/oooOo;Lcom/ninja/engine/oooOOOoO;Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;Lcom/ninja/engine/QB;)V

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_3
    const/4 v0, 0x0

    .line 59
    :goto_2
    return-object v0
.end method
