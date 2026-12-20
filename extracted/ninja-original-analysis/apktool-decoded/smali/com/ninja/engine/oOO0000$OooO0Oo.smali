.class public Lcom/ninja/engine/oOO0000$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOO0000;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Z:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/ooooOoO;

.field public OooO0O0:Lcom/ninja/engine/Em;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Em<",
            "TZ;>;"
        }
    .end annotation
.end field

.field public OooO0OO:Lcom/ninja/engine/oOo000O0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOo000O0<",
            "TZ;>;"
        }
    .end annotation
.end field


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


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/oOO0000$OooO0Oo;->OooO00o:Lcom/ninja/engine/ooooOoO;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/ninja/engine/oOO0000$OooO0Oo;->OooO0O0:Lcom/ninja/engine/Em;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/ninja/engine/oOO0000$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oOo000O0;

    .line 7
    .line 8
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/oOO0000$OooO0o0;Lcom/ninja/engine/Bc;)V
    .locals 4

    .line 1
    const-string v0, "DecodeJob.encode"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0o0oOO;->OooO00o(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-interface {p1}, Lcom/ninja/engine/oOO0000$OooO0o0;->OooO00o()Lcom/ninja/engine/oOO0oo0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oOO0000$OooO0Oo;->OooO00o:Lcom/ninja/engine/ooooOoO;

    .line 11
    .line 12
    new-instance v1, Lcom/ninja/engine/oO0oOo00;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/ninja/engine/oOO0000$OooO0Oo;->OooO0O0:Lcom/ninja/engine/Em;

    .line 15
    .line 16
    iget-object v3, p0, Lcom/ninja/engine/oOO0000$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oOo000O0;

    .line 17
    .line 18
    invoke-direct {v1, v2, v3, p2}, Lcom/ninja/engine/oO0oOo00;-><init>(Lcom/ninja/engine/oOo0000;Ljava/lang/Object;Lcom/ninja/engine/Bc;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p1, v0, v1}, Lcom/ninja/engine/oOO0oo0;->OooO0O0(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oOO0oo0$OooO0O0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/ninja/engine/oOO0000$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oOo000O0;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/ninja/engine/oOo000O0;->OooO0oo()V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/ninja/engine/oo0o0oOO;->OooO0o()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    iget-object p2, p0, Lcom/ninja/engine/oOO0000$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oOo000O0;

    .line 35
    .line 36
    invoke-virtual {p2}, Lcom/ninja/engine/oOo000O0;->OooO0oo()V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/ninja/engine/oo0o0oOO;->OooO0o()V

    .line 40
    .line 41
    .line 42
    throw p1
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0000$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oOo000O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public OooO0Oo(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/Em;Lcom/ninja/engine/oOo000O0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<X:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/ooooOoO;",
            "Lcom/ninja/engine/Em<",
            "TX;>;",
            "Lcom/ninja/engine/oOo000O0<",
            "TX;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOO0000$OooO0Oo;->OooO00o:Lcom/ninja/engine/ooooOoO;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oOO0000$OooO0Oo;->OooO0O0:Lcom/ninja/engine/Em;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/oOO0000$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oOo000O0;

    .line 6
    .line 7
    return-void
.end method
