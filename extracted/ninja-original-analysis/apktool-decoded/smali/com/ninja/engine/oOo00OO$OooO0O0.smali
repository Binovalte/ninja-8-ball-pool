.class public Lcom/ninja/engine/oOo00OO$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/PH;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOo00OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oo0o0OOO;

.field public final OooO0O0:Lcom/ninja/engine/oo0o0OOO;

.field public final OooO0OO:Lcom/ninja/engine/oo0o0OOO;

.field public final OooO0Oo:Lcom/ninja/engine/oo0o0OOO;

.field public final OooO0o:Lcom/ninja/engine/oOo00oo$OooO00o;

.field public final OooO0o0:Lcom/ninja/engine/oOo00Oo;

.field public final OooO0oO:Lcom/ninja/engine/Ag$OooO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Ag$OooO00o<",
            "Lcom/ninja/engine/oOo0o00<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oOo00Oo;Lcom/ninja/engine/oOo00oo$OooO00o;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/oOo00OO$OooO0O0$OooO00o;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOo00OO$OooO0O0$OooO00o;-><init>(Lcom/ninja/engine/oOo00OO$OooO0O0;)V

    .line 7
    .line 8
    .line 9
    const/16 v1, 0x96

    .line 10
    .line 11
    invoke-static {v1, v0}, Lcom/ninja/engine/oOoo00;->OooO0o0(ILcom/ninja/engine/oOoo00$OooO0Oo;)Lcom/ninja/engine/Ag$OooO00o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/ninja/engine/oOo00OO$OooO0O0;->OooO0oO:Lcom/ninja/engine/Ag$OooO00o;

    .line 16
    .line 17
    iput-object p1, p0, Lcom/ninja/engine/oOo00OO$OooO0O0;->OooO00o:Lcom/ninja/engine/oo0o0OOO;

    .line 18
    .line 19
    iput-object p2, p0, Lcom/ninja/engine/oOo00OO$OooO0O0;->OooO0O0:Lcom/ninja/engine/oo0o0OOO;

    .line 20
    .line 21
    iput-object p3, p0, Lcom/ninja/engine/oOo00OO$OooO0O0;->OooO0OO:Lcom/ninja/engine/oo0o0OOO;

    .line 22
    .line 23
    iput-object p4, p0, Lcom/ninja/engine/oOo00OO$OooO0O0;->OooO0Oo:Lcom/ninja/engine/oo0o0OOO;

    .line 24
    .line 25
    iput-object p5, p0, Lcom/ninja/engine/oOo00OO$OooO0O0;->OooO0o0:Lcom/ninja/engine/oOo00Oo;

    .line 26
    .line 27
    iput-object p6, p0, Lcom/ninja/engine/oOo00OO$OooO0O0;->OooO0o:Lcom/ninja/engine/oOo00oo$OooO00o;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/ooooOoO;ZZZZ)Lcom/ninja/engine/oOo0o00;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/ooooOoO;",
            "ZZZZ)",
            "Lcom/ninja/engine/oOo0o00<",
            "TR;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO$OooO0O0;->OooO0oO:Lcom/ninja/engine/Ag$OooO00o;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Ag$OooO00o;->OooO0O0()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/ninja/engine/oOo0o00;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    move-object v1, v0

    .line 14
    check-cast v1, Lcom/ninja/engine/oOo0o00;

    .line 15
    .line 16
    move-object v2, p1

    .line 17
    move v3, p2

    .line 18
    move v4, p3

    .line 19
    move v5, p4

    .line 20
    move v6, p5

    .line 21
    invoke-virtual/range {v1 .. v6}, Lcom/ninja/engine/oOo0o00;->OooOO0o(Lcom/ninja/engine/ooooOoO;ZZZZ)Lcom/ninja/engine/oOo0o00;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public OooO0O0()V
    .locals 1
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO$OooO0O0;->OooO00o:Lcom/ninja/engine/oo0o0OOO;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oOoOOo00;->OooO0OO(Ljava/util/concurrent/ExecutorService;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO$OooO0O0;->OooO0O0:Lcom/ninja/engine/oo0o0OOO;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/ninja/engine/oOoOOo00;->OooO0OO(Ljava/util/concurrent/ExecutorService;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO$OooO0O0;->OooO0OO:Lcom/ninja/engine/oo0o0OOO;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/oOoOOo00;->OooO0OO(Ljava/util/concurrent/ExecutorService;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO$OooO0O0;->OooO0Oo:Lcom/ninja/engine/oo0o0OOO;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/ninja/engine/oOoOOo00;->OooO0OO(Ljava/util/concurrent/ExecutorService;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
