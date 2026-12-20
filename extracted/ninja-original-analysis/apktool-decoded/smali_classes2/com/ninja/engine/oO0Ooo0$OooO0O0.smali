.class public final Lcom/ninja/engine/oO0Ooo0$OooO0O0;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oO0Ooo0;->OooO00o(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO;Z)Lcom/ninja/engine/oO0OoO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO0oo<",
        "Lcom/ninja/engine/oO0OoO;",
        "Lcom/ninja/engine/oO0OoO$OooO0O0;",
        "Lcom/ninja/engine/oO0OoO;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo0:Z

.field public final synthetic OooOo00:Lcom/ninja/engine/gl$OooO0oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/gl$OooO0oo<",
            "Lcom/ninja/engine/oO0OoO;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/gl$OooO0oo;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/gl$OooO0oo<",
            "Lcom/ninja/engine/oO0OoO;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0Ooo0$OooO0O0;->OooOo00:Lcom/ninja/engine/gl$OooO0oo;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/ninja/engine/oO0Ooo0$OooO0O0;->OooOo0:Z

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final OooO0OO(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO$OooO0O0;)Lcom/ninja/engine/oO0OoO;
    .locals 4
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0OoO$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/oO0OOo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, p2}, Lcom/ninja/engine/oO0OoO;->OoooOO0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oO0Ooo0$OooO0O0;->OooOo00:Lcom/ninja/engine/gl$OooO0oo;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lcom/ninja/engine/oO0OoO;

    .line 15
    .line 16
    invoke-interface {p2}, Lcom/ninja/engine/oO0OoO$OooO0O0;->getKey()Lcom/ninja/engine/oO0OoO$OooO0OO;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, v1}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    iget-boolean v0, p0, Lcom/ninja/engine/oO0Ooo0$OooO0O0;->OooOo0:Z

    .line 27
    .line 28
    check-cast p2, Lcom/ninja/engine/oO0OOo;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {p2}, Lcom/ninja/engine/oO0OOo;->oo000o()Lcom/ninja/engine/oO0OOo;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    :cond_1
    invoke-interface {p1, p2}, Lcom/ninja/engine/oO0OoO;->OoooOO0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/oO0Ooo0$OooO0O0;->OooOo00:Lcom/ninja/engine/gl$OooO0oo;

    .line 42
    .line 43
    iget-object v2, v1, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v2, Lcom/ninja/engine/oO0OoO;

    .line 46
    .line 47
    invoke-interface {p2}, Lcom/ninja/engine/oO0OoO$OooO0O0;->getKey()Lcom/ninja/engine/oO0OoO$OooO0OO;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-interface {v2, v3}, Lcom/ninja/engine/oO0OoO;->OooO00o(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    iput-object v2, v1, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p2, Lcom/ninja/engine/oO0OOo;

    .line 58
    .line 59
    invoke-interface {p2, v0}, Lcom/ninja/engine/oO0OOo;->o0000Ooo(Lcom/ninja/engine/oO0OoO$OooO0O0;)Lcom/ninja/engine/oO0OoO;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-interface {p1, p2}, Lcom/ninja/engine/oO0OoO;->OoooOO0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    return-object p1
.end method

.method public bridge synthetic Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oO0Ooo0$OooO0O0;->OooO0OO(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO$OooO0O0;)Lcom/ninja/engine/oO0OoO;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
