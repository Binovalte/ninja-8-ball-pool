.class public final Lcom/ninja/engine/Se$OooO0o;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/Se;->Oooo0OO(Ljava/nio/file/Path;Ljava/nio/file/Path;Lcom/ninja/engine/oo0OOO00;ZLcom/ninja/engine/oo0OOO00;)Ljava/nio/file/Path;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO00<",
        "Lcom/ninja/engine/oOooOO0;",
        "Lcom/ninja/engine/hE;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo0:Ljava/nio/file/Path;

.field public final synthetic OooOo00:Lcom/ninja/engine/oo0OOO00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OOO00<",
            "Lcom/ninja/engine/oO0OOOo;",
            "Ljava/nio/file/Path;",
            "Ljava/nio/file/Path;",
            "Lcom/ninja/engine/oO0OOo0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooOo0O:Ljava/nio/file/Path;

.field public final synthetic OooOo0o:Lcom/ninja/engine/oo0OOO00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OOO00<",
            "Ljava/nio/file/Path;",
            "Ljava/nio/file/Path;",
            "Ljava/lang/Exception;",
            "Lcom/ninja/engine/Qb;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OOO00;Ljava/nio/file/Path;Ljava/nio/file/Path;Lcom/ninja/engine/oo0OOO00;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OOO00<",
            "-",
            "Lcom/ninja/engine/oO0OOOo;",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/nio/file/Path;",
            "+",
            "Lcom/ninja/engine/oO0OOo0;",
            ">;",
            "Ljava/nio/file/Path;",
            "Ljava/nio/file/Path;",
            "Lcom/ninja/engine/oo0OOO00<",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/lang/Exception;",
            "+",
            "Lcom/ninja/engine/Qb;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo00:Lcom/ninja/engine/oo0OOO00;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo0:Ljava/nio/file/Path;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo0O:Ljava/nio/file/Path;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo0o:Lcom/ninja/engine/oo0OOO00;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final OooO0OO(Lcom/ninja/engine/oOooOO0;)V
    .locals 5
    .param p1    # Lcom/ninja/engine/oOooOO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "$this$visitFileTree"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/Se$OooO0o$OooO00o;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo00:Lcom/ninja/engine/oo0OOO00;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo0:Ljava/nio/file/Path;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo0O:Ljava/nio/file/Path;

    .line 13
    .line 14
    iget-object v4, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo0o:Lcom/ninja/engine/oo0OOO00;

    .line 15
    .line 16
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/ninja/engine/Se$OooO0o$OooO00o;-><init>(Lcom/ninja/engine/oo0OOO00;Ljava/nio/file/Path;Ljava/nio/file/Path;Lcom/ninja/engine/oo0OOO00;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, v0}, Lcom/ninja/engine/oOooOO0;->OooO0OO(Lcom/ninja/engine/oo0OO0oo;)V

    .line 20
    .line 21
    .line 22
    new-instance v0, Lcom/ninja/engine/Se$OooO0o$OooO0O0;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo00:Lcom/ninja/engine/oo0OOO00;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo0:Ljava/nio/file/Path;

    .line 27
    .line 28
    iget-object v3, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo0O:Ljava/nio/file/Path;

    .line 29
    .line 30
    iget-object v4, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo0o:Lcom/ninja/engine/oo0OOO00;

    .line 31
    .line 32
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/ninja/engine/Se$OooO0o$OooO0O0;-><init>(Lcom/ninja/engine/oo0OOO00;Ljava/nio/file/Path;Ljava/nio/file/Path;Lcom/ninja/engine/oo0OOO00;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1, v0}, Lcom/ninja/engine/oOooOO0;->OooO0O0(Lcom/ninja/engine/oo0OO0oo;)V

    .line 36
    .line 37
    .line 38
    new-instance v0, Lcom/ninja/engine/Se$OooO0o$OooO0OO;

    .line 39
    .line 40
    iget-object v1, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo0o:Lcom/ninja/engine/oo0OOO00;

    .line 41
    .line 42
    iget-object v2, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo0:Ljava/nio/file/Path;

    .line 43
    .line 44
    iget-object v3, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo0O:Ljava/nio/file/Path;

    .line 45
    .line 46
    invoke-direct {v0, v1, v2, v3}, Lcom/ninja/engine/Se$OooO0o$OooO0OO;-><init>(Lcom/ninja/engine/oo0OOO00;Ljava/nio/file/Path;Ljava/nio/file/Path;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1, v0}, Lcom/ninja/engine/oOooOO0;->OooO00o(Lcom/ninja/engine/oo0OO0oo;)V

    .line 50
    .line 51
    .line 52
    new-instance v0, Lcom/ninja/engine/Se$OooO0o$OooO0Oo;

    .line 53
    .line 54
    iget-object v1, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo0o:Lcom/ninja/engine/oo0OOO00;

    .line 55
    .line 56
    iget-object v2, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo0:Ljava/nio/file/Path;

    .line 57
    .line 58
    iget-object v3, p0, Lcom/ninja/engine/Se$OooO0o;->OooOo0O:Ljava/nio/file/Path;

    .line 59
    .line 60
    invoke-direct {v0, v1, v2, v3}, Lcom/ninja/engine/Se$OooO0o$OooO0Oo;-><init>(Lcom/ninja/engine/oo0OOO00;Ljava/nio/file/Path;Ljava/nio/file/Path;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p1, v0}, Lcom/ninja/engine/oOooOO0;->OooO0Oo(Lcom/ninja/engine/oo0OO0oo;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oOooOO0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Se$OooO0o;->OooO0OO(Lcom/ninja/engine/oOooOO0;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 7
    .line 8
    return-object p1
.end method
