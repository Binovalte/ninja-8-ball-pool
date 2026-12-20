.class public Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ra$OooOOOo$OooO0OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0O0:Ljava/lang/String;

.field public OooO0OO:Lcom/ninja/engine/yl;

.field public OooO0Oo:Landroid/app/PendingIntent;

.field public OooO0o:J

.field public OooO0o0:Landroid/app/PendingIntent;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;->OooO00o:Ljava/util/List;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;->OooO0O0:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/lang/String;)Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;->OooO00o:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-object p0
.end method

.method public OooO0O0()Lcom/ninja/engine/ra$OooOOOo$OooO0OO;
    .locals 9
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;->OooO00o:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    new-array v1, v1, [Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    move-object v2, v0

    .line 14
    check-cast v2, [Ljava/lang/String;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;->OooO0O0:Ljava/lang/String;

    .line 17
    .line 18
    filled-new-array {v0}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    new-instance v0, Lcom/ninja/engine/ra$OooOOOo$OooO0OO;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;->OooO0OO:Lcom/ninja/engine/yl;

    .line 25
    .line 26
    iget-object v4, p0, Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;->OooO0o0:Landroid/app/PendingIntent;

    .line 27
    .line 28
    iget-object v5, p0, Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;->OooO0Oo:Landroid/app/PendingIntent;

    .line 29
    .line 30
    iget-wide v7, p0, Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;->OooO0o:J

    .line 31
    .line 32
    move-object v1, v0

    .line 33
    invoke-direct/range {v1 .. v8}, Lcom/ninja/engine/ra$OooOOOo$OooO0OO;-><init>([Ljava/lang/String;Lcom/ninja/engine/yl;Landroid/app/PendingIntent;Landroid/app/PendingIntent;[Ljava/lang/String;J)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public OooO0OO(J)Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;->OooO0o:J

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0Oo(Landroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;
    .locals 0
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;->OooO0Oo:Landroid/app/PendingIntent;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0o0(Landroid/app/PendingIntent;Lcom/ninja/engine/yl;)Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;
    .locals 0
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/yl;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p2, p0, Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;->OooO0OO:Lcom/ninja/engine/yl;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOOo$OooO0OO$OooO00o;->OooO0o0:Landroid/app/PendingIntent;

    .line 4
    .line 5
    return-object p0
.end method
