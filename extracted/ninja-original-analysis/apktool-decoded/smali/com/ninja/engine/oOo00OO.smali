.class public Lcom/ninja/engine/oOo00OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOo00Oo;
.implements Lcom/ninja/engine/T5$OooO00o;
.implements Lcom/ninja/engine/oOo00oo$OooO00o;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oOo00OO$OooO0O0;,
        Lcom/ninja/engine/oOo00OO$OooO00o;,
        Lcom/ninja/engine/oOo00OO$OooO0OO;,
        Lcom/ninja/engine/oOo00OO$OooO0Oo;
    }
.end annotation


# static fields
.field public static final OooO:Ljava/lang/String; = "Engine"

.field public static final OooOO0:I = 0x96

.field public static final OooOO0O:Z


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oooOOO;

.field public final OooO0O0:Lcom/ninja/engine/oOo00oO;

.field public final OooO0OO:Lcom/ninja/engine/T5;

.field public final OooO0Oo:Lcom/ninja/engine/oOo00OO$OooO0O0;

.field public final OooO0o:Lcom/ninja/engine/oOo00OO$OooO0OO;

.field public final OooO0o0:Lcom/ninja/engine/Im;

.field public final OooO0oO:Lcom/ninja/engine/oOo00OO$OooO00o;

.field public final OooO0oo:Lcom/ninja/engine/o000OO0o;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "Engine"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput-boolean v0, Lcom/ninja/engine/oOo00OO;->OooOO0O:Z

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/T5;Lcom/ninja/engine/oOO0oo0$OooO00o;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oooOOO;Lcom/ninja/engine/oOo00oO;Lcom/ninja/engine/o000OO0o;Lcom/ninja/engine/oOo00OO$OooO0O0;Lcom/ninja/engine/oOo00OO$OooO00o;Lcom/ninja/engine/Im;Z)V
    .locals 11
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    move-object v7, p0

    move-object v8, p1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v8, v7, Lcom/ninja/engine/oOo00OO;->OooO0OO:Lcom/ninja/engine/T5;

    new-instance v9, Lcom/ninja/engine/oOo00OO$OooO0OO;

    move-object v0, p2

    invoke-direct {v9, p2}, Lcom/ninja/engine/oOo00OO$OooO0OO;-><init>(Lcom/ninja/engine/oOO0oo0$OooO00o;)V

    iput-object v9, v7, Lcom/ninja/engine/oOo00OO;->OooO0o:Lcom/ninja/engine/oOo00OO$OooO0OO;

    if-nez p9, :cond_0

    new-instance v0, Lcom/ninja/engine/o000OO0o;

    move/from16 v1, p13

    invoke-direct {v0, v1}, Lcom/ninja/engine/o000OO0o;-><init>(Z)V

    goto :goto_0

    :cond_0
    move-object/from16 v0, p9

    :goto_0
    iput-object v0, v7, Lcom/ninja/engine/oOo00OO;->OooO0oo:Lcom/ninja/engine/o000OO0o;

    invoke-virtual {v0, p0}, Lcom/ninja/engine/o000OO0o;->OooO0oO(Lcom/ninja/engine/oOo00oo$OooO00o;)V

    if-nez p8, :cond_1

    new-instance v0, Lcom/ninja/engine/oOo00oO;

    invoke-direct {v0}, Lcom/ninja/engine/oOo00oO;-><init>()V

    goto :goto_1

    :cond_1
    move-object/from16 v0, p8

    :goto_1
    iput-object v0, v7, Lcom/ninja/engine/oOo00OO;->OooO0O0:Lcom/ninja/engine/oOo00oO;

    if-nez p7, :cond_2

    new-instance v0, Lcom/ninja/engine/oooOOO;

    invoke-direct {v0}, Lcom/ninja/engine/oooOOO;-><init>()V

    goto :goto_2

    :cond_2
    move-object/from16 v0, p7

    :goto_2
    iput-object v0, v7, Lcom/ninja/engine/oOo00OO;->OooO00o:Lcom/ninja/engine/oooOOO;

    if-nez p10, :cond_3

    new-instance v10, Lcom/ninja/engine/oOo00OO$OooO0O0;

    move-object v0, v10

    move-object v1, p3

    move-object v2, p4

    move-object/from16 v3, p5

    move-object/from16 v4, p6

    move-object v5, p0

    move-object v6, p0

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/oOo00OO$OooO0O0;-><init>(Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oOo00Oo;Lcom/ninja/engine/oOo00oo$OooO00o;)V

    goto :goto_3

    :cond_3
    move-object/from16 v10, p10

    :goto_3
    iput-object v10, v7, Lcom/ninja/engine/oOo00OO;->OooO0Oo:Lcom/ninja/engine/oOo00OO$OooO0O0;

    if-nez p11, :cond_4

    new-instance v0, Lcom/ninja/engine/oOo00OO$OooO00o;

    invoke-direct {v0, v9}, Lcom/ninja/engine/oOo00OO$OooO00o;-><init>(Lcom/ninja/engine/oOO0000$OooO0o0;)V

    goto :goto_4

    :cond_4
    move-object/from16 v0, p11

    :goto_4
    iput-object v0, v7, Lcom/ninja/engine/oOo00OO;->OooO0oO:Lcom/ninja/engine/oOo00OO$OooO00o;

    if-nez p12, :cond_5

    new-instance v0, Lcom/ninja/engine/Im;

    invoke-direct {v0}, Lcom/ninja/engine/Im;-><init>()V

    goto :goto_5

    :cond_5
    move-object/from16 v0, p12

    :goto_5
    iput-object v0, v7, Lcom/ninja/engine/oOo00OO;->OooO0o0:Lcom/ninja/engine/Im;

    invoke-interface {p1, p0}, Lcom/ninja/engine/T5;->OooO0oO(Lcom/ninja/engine/T5$OooO00o;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/T5;Lcom/ninja/engine/oOO0oo0$OooO00o;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Z)V
    .locals 14

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move/from16 v13, p7

    .line 2
    invoke-direct/range {v0 .. v13}, Lcom/ninja/engine/oOo00OO;-><init>(Lcom/ninja/engine/T5;Lcom/ninja/engine/oOO0oo0$OooO00o;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oooOOO;Lcom/ninja/engine/oOo00oO;Lcom/ninja/engine/o000OO0o;Lcom/ninja/engine/oOo00OO$OooO0O0;Lcom/ninja/engine/oOo00OO$OooO00o;Lcom/ninja/engine/Im;Z)V

    return-void
.end method

.method public static OooOO0O(Ljava/lang/String;JLcom/ninja/engine/ooooOoO;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p0, " in "

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-static {p1, p2}, Lcom/ninja/engine/ooo00O0;->OooO00o(J)D

    .line 15
    .line 16
    .line 17
    move-result-wide p0

    .line 18
    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string p0, "ms, key: "

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final OooO(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/oOo00oo;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooooOoO;",
            ")",
            "Lcom/ninja/engine/oOo00oo<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOo00OO;->OooO0o(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/oOo00oo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00oo;->OooO0Oo()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/oOo00OO;->OooO0oo:Lcom/ninja/engine/o000OO0o;

    .line 11
    .line 12
    invoke-virtual {v1, p1, v0}, Lcom/ninja/engine/o000OO0o;->OooO00o(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oOo00oo;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-object v0
.end method

.method public OooO00o(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oOo00oo;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooooOoO;",
            "Lcom/ninja/engine/oOo00oo<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO;->OooO0oo:Lcom/ninja/engine/o000OO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o000OO0o;->OooO0Oo(Lcom/ninja/engine/ooooOoO;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Lcom/ninja/engine/oOo00oo;->OooO0o()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO;->OooO0OO:Lcom/ninja/engine/T5;

    .line 13
    .line 14
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/T5;->OooO0o(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/vm;)Lcom/ninja/engine/vm;

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/oOo00OO;->OooO0o0:Lcom/ninja/engine/Im;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/Im;->OooO00o(Lcom/ninja/engine/vm;Z)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/vm;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/vm;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/vm<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO;->OooO0o0:Lcom/ninja/engine/Im;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, p1, v1}, Lcom/ninja/engine/Im;->OooO00o(Lcom/ninja/engine/vm;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public declared-synchronized OooO0OO(Lcom/ninja/engine/oOo0o00;Lcom/ninja/engine/ooooOoO;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo0o00<",
            "*>;",
            "Lcom/ninja/engine/ooooOoO;",
            ")V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO;->OooO00o:Lcom/ninja/engine/oooOOO;

    .line 3
    .line 4
    invoke-virtual {v0, p2, p1}, Lcom/ninja/engine/oooOOO;->OooO0o0(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oOo0o00;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    monitor-exit p0

    .line 11
    throw p1
.end method

.method public declared-synchronized OooO0Oo(Lcom/ninja/engine/oOo0o00;Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oOo00oo;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo0o00<",
            "*>;",
            "Lcom/ninja/engine/ooooOoO;",
            "Lcom/ninja/engine/oOo00oo<",
            "*>;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    if-eqz p3, :cond_0

    .line 3
    .line 4
    :try_start_0
    invoke-virtual {p3}, Lcom/ninja/engine/oOo00oo;->OooO0o()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO;->OooO0oo:Lcom/ninja/engine/o000OO0o;

    .line 11
    .line 12
    invoke-virtual {v0, p2, p3}, Lcom/ninja/engine/o000OO0o;->OooO00o(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oOo00oo;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    iget-object p3, p0, Lcom/ninja/engine/oOo00OO;->OooO00o:Lcom/ninja/engine/oooOOO;

    .line 19
    .line 20
    invoke-virtual {p3, p2, p1}, Lcom/ninja/engine/oooOOO;->OooO0o0(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oOo0o00;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return-void

    .line 25
    :goto_1
    monitor-exit p0

    .line 26
    throw p1
.end method

.method public final OooO0o(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/oOo00oo;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooooOoO;",
            ")",
            "Lcom/ninja/engine/oOo00oo<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO;->OooO0OO:Lcom/ninja/engine/T5;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/T5;->OooO0oo(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/vm;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    instance-of v0, v2, Lcom/ninja/engine/oOo00oo;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    move-object p1, v2

    .line 16
    check-cast p1, Lcom/ninja/engine/oOo00oo;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    new-instance v0, Lcom/ninja/engine/oOo00oo;

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    const/4 v4, 0x1

    .line 23
    move-object v1, v0

    .line 24
    move-object v5, p1

    .line 25
    move-object v6, p0

    .line 26
    invoke-direct/range {v1 .. v6}, Lcom/ninja/engine/oOo00oo;-><init>(Lcom/ninja/engine/vm;ZZLcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oOo00oo$OooO00o;)V

    .line 27
    .line 28
    .line 29
    move-object p1, v0

    .line 30
    :goto_0
    return-object p1
.end method

.method public OooO0o0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO;->OooO0o:Lcom/ninja/engine/oOo00OO$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00OO$OooO0OO;->OooO00o()Lcom/ninja/engine/oOO0oo0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/ninja/engine/oOO0oo0;->clear()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooO0oO(Lcom/bumptech/glide/OooO0OO;Ljava/lang/Object;Lcom/ninja/engine/ooooOoO;IILjava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Gh;Lcom/ninja/engine/oOO0oo0o;Ljava/util/Map;ZZLcom/ninja/engine/Bc;ZZZZLcom/ninja/engine/zm;Ljava/util/concurrent/Executor;)Lcom/ninja/engine/oOo00OO$OooO0Oo;
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/bumptech/glide/OooO0OO;",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/ooooOoO;",
            "II",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "TR;>;",
            "Lcom/ninja/engine/Gh;",
            "Lcom/ninja/engine/oOO0oo0o;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/ninja/engine/EA<",
            "*>;>;ZZ",
            "Lcom/ninja/engine/Bc;",
            "ZZZZ",
            "Lcom/ninja/engine/zm;",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Lcom/ninja/engine/oOo00OO$OooO0Oo;"
        }
    .end annotation

    move-object/from16 v15, p0

    .line 1
    sget-boolean v0, Lcom/ninja/engine/oOo00OO;->OooOO0O:Z

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/ninja/engine/ooo00O0;->OooO0O0()J

    move-result-wide v0

    :goto_0
    move-wide v13, v0

    goto :goto_1

    :cond_0
    const-wide/16 v0, 0x0

    goto :goto_0

    :goto_1
    iget-object v0, v15, Lcom/ninja/engine/oOo00OO;->OooO0O0:Lcom/ninja/engine/oOo00oO;

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move/from16 v3, p4

    move/from16 v4, p5

    move-object/from16 v5, p10

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p13

    invoke-virtual/range {v0 .. v8}, Lcom/ninja/engine/oOo00oO;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/ooooOoO;IILjava/util/Map;Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bc;)Lcom/ninja/engine/oOo00o;

    move-result-object v0

    monitor-enter p0

    move/from16 v12, p14

    :try_start_0
    invoke-virtual {v15, v0, v12, v13, v14}, Lcom/ninja/engine/oOo00OO;->OooOO0(Lcom/ninja/engine/oOo00o;ZJ)Lcom/ninja/engine/oOo00oo;

    move-result-object v1

    if-nez v1, :cond_1

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move/from16 v12, p11

    move-wide/from16 v22, v13

    move/from16 v13, p12

    move-object/from16 v14, p13

    move/from16 v15, p14

    move/from16 v16, p15

    move/from16 v17, p16

    move/from16 v18, p17

    move-object/from16 v19, p18

    move-object/from16 v20, p19

    move-object/from16 v21, v0

    invoke-virtual/range {v1 .. v23}, Lcom/ninja/engine/oOo00OO;->OooOOO(Lcom/bumptech/glide/OooO0OO;Ljava/lang/Object;Lcom/ninja/engine/ooooOoO;IILjava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Gh;Lcom/ninja/engine/oOO0oo0o;Ljava/util/Map;ZZLcom/ninja/engine/Bc;ZZZZLcom/ninja/engine/zm;Ljava/util/concurrent/Executor;Lcom/ninja/engine/oOo00o;J)Lcom/ninja/engine/oOo00OO$OooO0Oo;

    move-result-object v0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v0, Lcom/ninja/engine/oO0oOo;->OooOo0o:Lcom/ninja/engine/oO0oOo;

    const/4 v2, 0x0

    move-object/from16 v3, p18

    invoke-interface {v3, v1, v0, v2}, Lcom/ninja/engine/zm;->OooO0O0(Lcom/ninja/engine/vm;Lcom/ninja/engine/oO0oOo;Z)V

    const/4 v0, 0x0

    return-object v0

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final OooO0oo(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/oOo00oo;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooooOoO;",
            ")",
            "Lcom/ninja/engine/oOo00oo<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO;->OooO0oo:Lcom/ninja/engine/o000OO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o000OO0o;->OooO0o0(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/oOo00oo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00oo;->OooO0Oo()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-object p1
.end method

.method public final OooOO0(Lcom/ninja/engine/oOo00o;ZJ)Lcom/ninja/engine/oOo00oo;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00o;",
            "ZJ)",
            "Lcom/ninja/engine/oOo00oo<",
            "*>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOo00OO;->OooO0oo(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/oOo00oo;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    if-eqz p2, :cond_2

    .line 10
    .line 11
    sget-boolean v0, Lcom/ninja/engine/oOo00OO;->OooOO0O:Z

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const-string v0, "Loaded resource from active resources"

    .line 16
    .line 17
    invoke-static {v0, p3, p4, p1}, Lcom/ninja/engine/oOo00OO;->OooOO0O(Ljava/lang/String;JLcom/ninja/engine/ooooOoO;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-object p2

    .line 21
    :cond_2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOo00OO;->OooO(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/oOo00oo;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    if-eqz p2, :cond_4

    .line 26
    .line 27
    sget-boolean v0, Lcom/ninja/engine/oOo00OO;->OooOO0O:Z

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    const-string v0, "Loaded resource from cache"

    .line 32
    .line 33
    invoke-static {v0, p3, p4, p1}, Lcom/ninja/engine/oOo00OO;->OooOO0O(Ljava/lang/String;JLcom/ninja/engine/ooooOoO;)V

    .line 34
    .line 35
    .line 36
    :cond_3
    return-object p2

    .line 37
    :cond_4
    return-object v0
.end method

.method public OooOO0o(Lcom/ninja/engine/vm;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/vm<",
            "*>;)V"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/oOo00oo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/oOo00oo;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00oo;->OooO0oO()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    const-string v0, "Cannot release anything but an EngineResource"

    .line 14
    .line 15
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method public final OooOOO(Lcom/bumptech/glide/OooO0OO;Ljava/lang/Object;Lcom/ninja/engine/ooooOoO;IILjava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Gh;Lcom/ninja/engine/oOO0oo0o;Ljava/util/Map;ZZLcom/ninja/engine/Bc;ZZZZLcom/ninja/engine/zm;Ljava/util/concurrent/Executor;Lcom/ninja/engine/oOo00o;J)Lcom/ninja/engine/oOo00OO$OooO0Oo;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/bumptech/glide/OooO0OO;",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/ooooOoO;",
            "II",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "TR;>;",
            "Lcom/ninja/engine/Gh;",
            "Lcom/ninja/engine/oOO0oo0o;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/ninja/engine/EA<",
            "*>;>;ZZ",
            "Lcom/ninja/engine/Bc;",
            "ZZZZ",
            "Lcom/ninja/engine/zm;",
            "Ljava/util/concurrent/Executor;",
            "Lcom/ninja/engine/oOo00o;",
            "J)",
            "Lcom/ninja/engine/oOo00OO$OooO0Oo;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p18

    move-object/from16 v2, p19

    move-object/from16 v15, p20

    move-wide/from16 v13, p21

    .line 1
    iget-object v3, v0, Lcom/ninja/engine/oOo00OO;->OooO00o:Lcom/ninja/engine/oooOOO;

    move/from16 v12, p17

    invoke-virtual {v3, v15, v12}, Lcom/ninja/engine/oooOOO;->OooO00o(Lcom/ninja/engine/ooooOoO;Z)Lcom/ninja/engine/oOo0o00;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {v3, v1, v2}, Lcom/ninja/engine/oOo0o00;->OooO00o(Lcom/ninja/engine/zm;Ljava/util/concurrent/Executor;)V

    sget-boolean v2, Lcom/ninja/engine/oOo00OO;->OooOO0O:Z

    if-eqz v2, :cond_0

    const-string v2, "Added to existing load"

    invoke-static {v2, v13, v14, v15}, Lcom/ninja/engine/oOo00OO;->OooOO0O(Ljava/lang/String;JLcom/ninja/engine/ooooOoO;)V

    :cond_0
    new-instance v2, Lcom/ninja/engine/oOo00OO$OooO0Oo;

    invoke-direct {v2, v0, v1, v3}, Lcom/ninja/engine/oOo00OO$OooO0Oo;-><init>(Lcom/ninja/engine/oOo00OO;Lcom/ninja/engine/zm;Lcom/ninja/engine/oOo0o00;)V

    return-object v2

    :cond_1
    iget-object v3, v0, Lcom/ninja/engine/oOo00OO;->OooO0Oo:Lcom/ninja/engine/oOo00OO$OooO0O0;

    move-object/from16 v4, p20

    move/from16 v5, p14

    move/from16 v6, p15

    move/from16 v7, p16

    move/from16 v8, p17

    invoke-virtual/range {v3 .. v8}, Lcom/ninja/engine/oOo00OO$OooO0O0;->OooO00o(Lcom/ninja/engine/ooooOoO;ZZZZ)Lcom/ninja/engine/oOo0o00;

    move-result-object v11

    move-object/from16 v19, v11

    iget-object v3, v0, Lcom/ninja/engine/oOo00OO;->OooO0oO:Lcom/ninja/engine/oOo00OO$OooO00o;

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    move-object/from16 v6, p20

    move-object/from16 v7, p3

    move/from16 v8, p4

    move/from16 v9, p5

    move-object/from16 v10, p6

    move-object v1, v11

    move-object/from16 v11, p7

    move-object/from16 v12, p8

    move-object/from16 v13, p9

    move-object/from16 v14, p10

    move-object v2, v15

    move/from16 v15, p11

    move/from16 v16, p12

    move/from16 v17, p17

    move-object/from16 v18, p13

    invoke-virtual/range {v3 .. v19}, Lcom/ninja/engine/oOo00OO$OooO00o;->OooO00o(Lcom/bumptech/glide/OooO0OO;Ljava/lang/Object;Lcom/ninja/engine/oOo00o;Lcom/ninja/engine/ooooOoO;IILjava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Gh;Lcom/ninja/engine/oOO0oo0o;Ljava/util/Map;ZZZLcom/ninja/engine/Bc;Lcom/ninja/engine/oOO0000$OooO0O0;)Lcom/ninja/engine/oOO0000;

    move-result-object v3

    iget-object v4, v0, Lcom/ninja/engine/oOo00OO;->OooO00o:Lcom/ninja/engine/oooOOO;

    invoke-virtual {v4, v2, v1}, Lcom/ninja/engine/oooOOO;->OooO0Oo(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oOo0o00;)V

    move-object v5, v1

    move-object v4, v2

    move-object/from16 v1, p18

    move-object/from16 v2, p19

    invoke-virtual {v5, v1, v2}, Lcom/ninja/engine/oOo0o00;->OooO00o(Lcom/ninja/engine/zm;Ljava/util/concurrent/Executor;)V

    invoke-virtual {v5, v3}, Lcom/ninja/engine/oOo0o00;->OooOo00(Lcom/ninja/engine/oOO0000;)V

    sget-boolean v2, Lcom/ninja/engine/oOo00OO;->OooOO0O:Z

    if-eqz v2, :cond_2

    const-string v2, "Started new load"

    move-wide/from16 v6, p21

    invoke-static {v2, v6, v7, v4}, Lcom/ninja/engine/oOo00OO;->OooOO0O(Ljava/lang/String;JLcom/ninja/engine/ooooOoO;)V

    :cond_2
    new-instance v2, Lcom/ninja/engine/oOo00OO$OooO0Oo;

    invoke-direct {v2, v0, v1, v5}, Lcom/ninja/engine/oOo00OO$OooO0Oo;-><init>(Lcom/ninja/engine/oOo00OO;Lcom/ninja/engine/zm;Lcom/ninja/engine/oOo0o00;)V

    return-object v2
.end method

.method public OooOOO0()V
    .locals 1
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO;->OooO0Oo:Lcom/ninja/engine/oOo00OO$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00OO$OooO0O0;->OooO0O0()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO;->OooO0o:Lcom/ninja/engine/oOo00OO$OooO0OO;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00OO$OooO0OO;->OooO0O0()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oOo00OO;->OooO0oo:Lcom/ninja/engine/o000OO0o;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/ninja/engine/o000OO0o;->OooO0oo()V

    .line 14
    .line 15
    .line 16
    return-void
.end method
