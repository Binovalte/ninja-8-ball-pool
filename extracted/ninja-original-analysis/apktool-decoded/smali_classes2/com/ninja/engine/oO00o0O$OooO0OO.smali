.class public final Lcom/ninja/engine/oO00o0O$OooO0OO;
.super Lcom/ninja/engine/Oooo0O0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO00o0O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO0OO"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/Oooo0O0<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oo0OO0oo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "TK;TV;TE;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOo00:Lcom/ninja/engine/oO00o0O;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oO00o0O<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO00o0O;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oO00o0O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TK;-TV;+TE;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO00o0O$OooO0OO;->OooOo00:Lcom/ninja/engine/oO00o0O;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/Oooo0O0;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/oO00o0O$OooO0OO;->OooOOoo:Lcom/ninja/engine/oo0OO0oo;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00o0O$OooO0OO;->OooOo00:Lcom/ninja/engine/oO00o0O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Oooo0;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public add(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oO0OOOOo;->OooO0OO()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/ninja/engine/O000000O;

    .line 5
    .line 6
    invoke-direct {p1}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p1
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00o0O$OooO0OO;->OooOo00:Lcom/ninja/engine/oO00o0O;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oO00o0O;->core:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lcom/ninja/engine/oO00o0O$OooO00o;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/oO00o0O$OooO0OO;->OooOOoo:Lcom/ninja/engine/oo0OO0oo;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO00o0O$OooO00o;->OooO0o0(Lcom/ninja/engine/oo0OO0oo;)Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
