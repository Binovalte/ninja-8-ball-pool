.class public Lcom/ninja/engine/o0OoooOO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0OoooOO$OooO00o;
    }
.end annotation


# static fields
.field public static OooO0Oo:Z = false


# instance fields
.field public OooO00o:Ljava/lang/String;

.field public OooO0O0:Z

.field public OooO0OO:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/o0OoooOO;->OooO0O0:Z

    .line 6
    .line 7
    iput-object p1, p0, Lcom/ninja/engine/o0OoooOO;->OooO00o:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public static OooO0Oo(Ljava/lang/String;)Lcom/ninja/engine/o0OoooO;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/o0OoooOo;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0OoooOO;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0OoooOO;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/o0OoooOO;->OooO0OO()Lcom/ninja/engine/o0OoooO;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final OooO00o(Lcom/ninja/engine/o0Oooo0;ILcom/ninja/engine/o0OoooOO$OooO00o;Z[C)Lcom/ninja/engine/o0Oooo0;
    .locals 3

    .line 1
    sget-boolean v0, Lcom/ninja/engine/o0OoooOO;->OooO0Oo:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "CREATE "

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, " at "

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    aget-char v2, p5, p2

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 38
    .line 39
    .line 40
    move-result p3

    .line 41
    const/4 v0, 0x0

    .line 42
    packed-switch p3, :pswitch_data_0

    .line 43
    .line 44
    .line 45
    move-object p3, v0

    .line 46
    goto :goto_1

    .line 47
    :pswitch_0
    invoke-static {p5}, Lcom/ninja/engine/o0Ooooo;->OooOooO([C)Lcom/ninja/engine/o0Oooo0;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    goto :goto_1

    .line 52
    :pswitch_1
    invoke-static {p5}, Lcom/ninja/engine/o0Oooo0o;->OooOooo([C)Lcom/ninja/engine/o0Oooo0;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    goto :goto_1

    .line 57
    :pswitch_2
    invoke-static {p5}, Lcom/ninja/engine/o0Ooooo0;->OooOooO([C)Lcom/ninja/engine/o0Oooo0;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    goto :goto_1

    .line 62
    :pswitch_3
    invoke-static {p5}, Lcom/ninja/engine/o0Oooo;->OooOooO([C)Lcom/ninja/engine/o0Oooo0;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    goto :goto_1

    .line 67
    :pswitch_4
    invoke-static {p5}, Lcom/ninja/engine/o0Ooo0oo;->OooOooo([C)Lcom/ninja/engine/o0Oooo0;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    :goto_0
    add-int/lit8 p2, p2, 0x1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :pswitch_5
    invoke-static {p5}, Lcom/ninja/engine/o0OoooO;->OoooooO([C)Lcom/ninja/engine/o0OoooO;

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    goto :goto_0

    .line 79
    :goto_1
    if-nez p3, :cond_1

    .line 80
    .line 81
    return-object v0

    .line 82
    :cond_1
    iget p5, p0, Lcom/ninja/engine/o0OoooOO;->OooO0OO:I

    .line 83
    .line 84
    invoke-virtual {p3, p5}, Lcom/ninja/engine/o0Oooo0;->OooOoO(I)V

    .line 85
    .line 86
    .line 87
    if-eqz p4, :cond_2

    .line 88
    .line 89
    int-to-long p4, p2

    .line 90
    invoke-virtual {p3, p4, p5}, Lcom/ninja/engine/o0Oooo0;->OooOoOO(J)V

    .line 91
    .line 92
    .line 93
    :cond_2
    instance-of p2, p1, Lcom/ninja/engine/o0Ooo;

    .line 94
    .line 95
    if-eqz p2, :cond_3

    .line 96
    .line 97
    check-cast p1, Lcom/ninja/engine/o0Ooo;

    .line 98
    .line 99
    invoke-virtual {p3, p1}, Lcom/ninja/engine/o0Oooo0;->OooOo0o(Lcom/ninja/engine/o0Ooo;)V

    .line 100
    .line 101
    .line 102
    :cond_3
    return-object p3

    .line 103
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final OooO0O0(ICLcom/ninja/engine/o0Oooo0;[C)Lcom/ninja/engine/o0Oooo0;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/o0OoooOo;
        }
    .end annotation

    const/16 v0, 0x9

    if-eq p2, v0, :cond_7

    const/16 v0, 0xa

    if-eq p2, v0, :cond_7

    const/16 v0, 0xd

    if-eq p2, v0, :cond_7

    const/16 v0, 0x20

    if-eq p2, v0, :cond_7

    const/16 v0, 0x22

    if-eq p2, v0, :cond_5

    const/16 v0, 0x27

    if-eq p2, v0, :cond_5

    const/16 v0, 0x5b

    if-eq p2, v0, :cond_4

    const/16 v0, 0x5d

    if-eq p2, v0, :cond_3

    const/16 v0, 0x7b

    if-eq p2, v0, :cond_2

    const/16 v0, 0x7d

    if-eq p2, v0, :cond_3

    packed-switch p2, :pswitch_data_0

    .line 1
    instance-of v0, p3, Lcom/ninja/engine/o0Ooo;

    if-eqz v0, :cond_1

    instance-of v0, p3, Lcom/ninja/engine/o0OoooO;

    if-nez v0, :cond_1

    sget-object v4, Lcom/ninja/engine/o0OoooOO$OooO00o;->OooOoO0:Lcom/ninja/engine/o0OoooOO$OooO00o;

    const/4 v5, 0x1

    move-object v1, p0

    move-object v2, p3

    move v3, p1

    move-object v6, p4

    invoke-virtual/range {v1 .. v6}, Lcom/ninja/engine/o0OoooOO;->OooO00o(Lcom/ninja/engine/o0Oooo0;ILcom/ninja/engine/o0OoooOO$OooO00o;Z[C)Lcom/ninja/engine/o0Oooo0;

    move-result-object p3

    move-object p4, p3

    check-cast p4, Lcom/ninja/engine/o0Ooooo;

    int-to-long v0, p1

    invoke-virtual {p4, p2, v0, v1}, Lcom/ninja/engine/o0Ooooo;->Oooo00o(CJ)Z

    move-result p1

    if-eqz p1, :cond_0

    goto/16 :goto_0

    :cond_0
    new-instance p1, Lcom/ninja/engine/o0OoooOo;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "incorrect token <"

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string p2, "> at line "

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p2, p0, Lcom/ninja/engine/o0OoooOO;->OooO0OO:I

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2, p4}, Lcom/ninja/engine/o0OoooOo;-><init>(Ljava/lang/String;Lcom/ninja/engine/o0Oooo0;)V

    throw p1

    :cond_1
    sget-object v3, Lcom/ninja/engine/o0OoooOO$OooO00o;->OooOo:Lcom/ninja/engine/o0OoooOO$OooO00o;

    const/4 v4, 0x1

    move-object v0, p0

    move-object v1, p3

    move v2, p1

    move-object v5, p4

    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/o0OoooOO;->OooO00o(Lcom/ninja/engine/o0Oooo0;ILcom/ninja/engine/o0OoooOO$OooO00o;Z[C)Lcom/ninja/engine/o0Oooo0;

    move-result-object p3

    goto/16 :goto_0

    :pswitch_0
    const/4 p2, 0x1

    add-int/2addr p1, p2

    array-length v0, p4

    if-ge p1, v0, :cond_7

    aget-char p1, p4, p1

    const/16 p4, 0x2f

    if-ne p1, p4, :cond_7

    iput-boolean p2, p0, Lcom/ninja/engine/o0OoooOO;->OooO0O0:Z

    goto/16 :goto_0

    :pswitch_1
    sget-object v3, Lcom/ninja/engine/o0OoooOO$OooO00o;->OooOo0O:Lcom/ninja/engine/o0OoooOO$OooO00o;

    const/4 v4, 0x1

    move-object v0, p0

    move-object v1, p3

    move v2, p1

    move-object v5, p4

    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/o0OoooOO;->OooO00o(Lcom/ninja/engine/o0Oooo0;ILcom/ninja/engine/o0OoooOO$OooO00o;Z[C)Lcom/ninja/engine/o0Oooo0;

    move-result-object p3

    goto :goto_0

    :cond_2
    sget-object v3, Lcom/ninja/engine/o0OoooOO$OooO00o;->OooOo00:Lcom/ninja/engine/o0OoooOO$OooO00o;

    const/4 v4, 0x1

    move-object v0, p0

    move-object v1, p3

    move v2, p1

    move-object v5, p4

    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/o0OoooOO;->OooO00o(Lcom/ninja/engine/o0Oooo0;ILcom/ninja/engine/o0OoooOO$OooO00o;Z[C)Lcom/ninja/engine/o0Oooo0;

    move-result-object p3

    goto :goto_0

    :cond_3
    add-int/lit8 p2, p1, -0x1

    int-to-long v0, p2

    invoke-virtual {p3, v0, v1}, Lcom/ninja/engine/o0Oooo0;->OooOo(J)V

    invoke-virtual {p3}, Lcom/ninja/engine/o0Oooo0;->OooO0o()Lcom/ninja/engine/o0Oooo0;

    move-result-object p3

    int-to-long p1, p1

    invoke-virtual {p3, p1, p2}, Lcom/ninja/engine/o0Oooo0;->OooOo(J)V

    goto :goto_0

    :cond_4
    sget-object v3, Lcom/ninja/engine/o0OoooOO$OooO00o;->OooOo0:Lcom/ninja/engine/o0OoooOO$OooO00o;

    const/4 v4, 0x1

    move-object v0, p0

    move-object v1, p3

    move v2, p1

    move-object v5, p4

    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/o0OoooOO;->OooO00o(Lcom/ninja/engine/o0Oooo0;ILcom/ninja/engine/o0OoooOO$OooO00o;Z[C)Lcom/ninja/engine/o0Oooo0;

    move-result-object p3

    goto :goto_0

    :cond_5
    instance-of p2, p3, Lcom/ninja/engine/o0OoooO;

    if-eqz p2, :cond_6

    sget-object v3, Lcom/ninja/engine/o0OoooOO$OooO00o;->OooOo:Lcom/ninja/engine/o0OoooOO$OooO00o;

    const/4 v4, 0x1

    move-object v0, p0

    move-object v1, p3

    move v2, p1

    move-object v5, p4

    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/o0OoooOO;->OooO00o(Lcom/ninja/engine/o0Oooo0;ILcom/ninja/engine/o0OoooOO$OooO00o;Z[C)Lcom/ninja/engine/o0Oooo0;

    move-result-object p3

    goto :goto_0

    :cond_6
    sget-object v3, Lcom/ninja/engine/o0OoooOO$OooO00o;->OooOo0o:Lcom/ninja/engine/o0OoooOO$OooO00o;

    const/4 v4, 0x1

    move-object v0, p0

    move-object v1, p3

    move v2, p1

    move-object v5, p4

    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/o0OoooOO;->OooO00o(Lcom/ninja/engine/o0Oooo0;ILcom/ninja/engine/o0OoooOO$OooO00o;Z[C)Lcom/ninja/engine/o0Oooo0;

    move-result-object p3

    :cond_7
    :goto_0
    :pswitch_2
    return-object p3

    :pswitch_data_0
    .packed-switch 0x2b
        :pswitch_1
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_2
    .end packed-switch
.end method

.method public OooO0OO()Lcom/ninja/engine/o0OoooO;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/o0OoooOo;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/ninja/engine/o0OoooOO;->OooO00o:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/String;->toCharArray()[C

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    array-length v2, v1

    .line 10
    const/4 v3, 0x1

    .line 11
    iput v3, v0, Lcom/ninja/engine/o0OoooOO;->OooO0OO:I

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    :goto_0
    const/16 v6, 0xa

    .line 16
    .line 17
    const/4 v7, -0x1

    .line 18
    if-ge v5, v2, :cond_2

    .line 19
    .line 20
    aget-char v8, v1, v5

    .line 21
    .line 22
    const/16 v9, 0x7b

    .line 23
    .line 24
    if-ne v8, v9, :cond_0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    if-ne v8, v6, :cond_1

    .line 28
    .line 29
    iget v6, v0, Lcom/ninja/engine/o0OoooOO;->OooO0OO:I

    .line 30
    .line 31
    add-int/2addr v6, v3

    .line 32
    iput v6, v0, Lcom/ninja/engine/o0OoooOO;->OooO0OO:I

    .line 33
    .line 34
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    const/4 v5, -0x1

    .line 38
    :goto_1
    if-eq v5, v7, :cond_19

    .line 39
    .line 40
    invoke-static {v1}, Lcom/ninja/engine/o0OoooO;->OoooooO([C)Lcom/ninja/engine/o0OoooO;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    iget v8, v0, Lcom/ninja/engine/o0OoooOO;->OooO0OO:I

    .line 45
    .line 46
    invoke-virtual {v7, v8}, Lcom/ninja/engine/o0Oooo0;->OooOoO(I)V

    .line 47
    .line 48
    .line 49
    int-to-long v8, v5

    .line 50
    invoke-virtual {v7, v8, v9}, Lcom/ninja/engine/o0Oooo0;->OooOoOO(J)V

    .line 51
    .line 52
    .line 53
    add-int/2addr v5, v3

    .line 54
    move-object v8, v7

    .line 55
    :goto_2
    if-ge v5, v2, :cond_15

    .line 56
    .line 57
    aget-char v9, v1, v5

    .line 58
    .line 59
    if-ne v9, v6, :cond_3

    .line 60
    .line 61
    iget v10, v0, Lcom/ninja/engine/o0OoooOO;->OooO0OO:I

    .line 62
    .line 63
    add-int/2addr v10, v3

    .line 64
    iput v10, v0, Lcom/ninja/engine/o0OoooOO;->OooO0OO:I

    .line 65
    .line 66
    :cond_3
    iget-boolean v10, v0, Lcom/ninja/engine/o0OoooOO;->OooO0O0:Z

    .line 67
    .line 68
    if-eqz v10, :cond_4

    .line 69
    .line 70
    if-ne v9, v6, :cond_14

    .line 71
    .line 72
    iput-boolean v4, v0, Lcom/ninja/engine/o0OoooOO;->OooO0O0:Z

    .line 73
    .line 74
    :cond_4
    if-nez v8, :cond_5

    .line 75
    .line 76
    goto/16 :goto_7

    .line 77
    .line 78
    :cond_5
    invoke-virtual {v8}, Lcom/ninja/engine/o0Oooo0;->OooOo00()Z

    .line 79
    .line 80
    .line 81
    move-result v10

    .line 82
    if-eqz v10, :cond_7

    .line 83
    .line 84
    :cond_6
    invoke-virtual {v0, v5, v9, v8, v1}, Lcom/ninja/engine/o0OoooOO;->OooO0O0(ICLcom/ninja/engine/o0Oooo0;[C)Lcom/ninja/engine/o0Oooo0;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    goto/16 :goto_6

    .line 89
    .line 90
    :cond_7
    instance-of v10, v8, Lcom/ninja/engine/o0OoooO;

    .line 91
    .line 92
    const/16 v11, 0x7d

    .line 93
    .line 94
    if-eqz v10, :cond_8

    .line 95
    .line 96
    if-ne v9, v11, :cond_6

    .line 97
    .line 98
    :goto_3
    goto :goto_4

    .line 99
    :cond_8
    instance-of v10, v8, Lcom/ninja/engine/o0Ooo0oo;

    .line 100
    .line 101
    const/16 v12, 0x5d

    .line 102
    .line 103
    if-eqz v10, :cond_9

    .line 104
    .line 105
    if-ne v9, v12, :cond_6

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_9
    instance-of v10, v8, Lcom/ninja/engine/o0Ooooo0;

    .line 109
    .line 110
    const-wide/16 v13, 0x1

    .line 111
    .line 112
    if-eqz v10, :cond_a

    .line 113
    .line 114
    iget-wide v10, v8, Lcom/ninja/engine/o0Oooo0;->OooOo00:J

    .line 115
    .line 116
    long-to-int v12, v10

    .line 117
    aget-char v12, v1, v12

    .line 118
    .line 119
    if-ne v12, v9, :cond_12

    .line 120
    .line 121
    add-long/2addr v10, v13

    .line 122
    invoke-virtual {v8, v10, v11}, Lcom/ninja/engine/o0Oooo0;->OooOoOO(J)V

    .line 123
    .line 124
    .line 125
    :goto_4
    add-int/lit8 v9, v5, -0x1

    .line 126
    .line 127
    int-to-long v9, v9

    .line 128
    invoke-virtual {v8, v9, v10}, Lcom/ninja/engine/o0Oooo0;->OooOo(J)V

    .line 129
    .line 130
    .line 131
    goto/16 :goto_6

    .line 132
    .line 133
    :cond_a
    instance-of v15, v8, Lcom/ninja/engine/o0Ooooo;

    .line 134
    .line 135
    if-eqz v15, :cond_c

    .line 136
    .line 137
    move-object v15, v8

    .line 138
    check-cast v15, Lcom/ninja/engine/o0Ooooo;

    .line 139
    .line 140
    int-to-long v3, v5

    .line 141
    invoke-virtual {v15, v9, v3, v4}, Lcom/ninja/engine/o0Ooooo;->Oooo00o(CJ)Z

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    if-eqz v3, :cond_b

    .line 146
    .line 147
    goto :goto_5

    .line 148
    :cond_b
    new-instance v1, Lcom/ninja/engine/o0OoooOo;

    .line 149
    .line 150
    new-instance v2, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 153
    .line 154
    .line 155
    const-string v3, "parsing incorrect token "

    .line 156
    .line 157
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v15}, Lcom/ninja/engine/o0Oooo0;->OooO0o0()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    const-string v3, " at line "

    .line 168
    .line 169
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    iget v3, v0, Lcom/ninja/engine/o0OoooOO;->OooO0OO:I

    .line 173
    .line 174
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-direct {v1, v2, v15}, Lcom/ninja/engine/o0OoooOo;-><init>(Ljava/lang/String;Lcom/ninja/engine/o0Oooo0;)V

    .line 182
    .line 183
    .line 184
    throw v1

    .line 185
    :cond_c
    :goto_5
    instance-of v3, v8, Lcom/ninja/engine/o0Oooo0o;

    .line 186
    .line 187
    if-nez v3, :cond_d

    .line 188
    .line 189
    if-eqz v10, :cond_f

    .line 190
    .line 191
    :cond_d
    iget-wide v3, v8, Lcom/ninja/engine/o0Oooo0;->OooOo00:J

    .line 192
    .line 193
    long-to-int v10, v3

    .line 194
    aget-char v10, v1, v10

    .line 195
    .line 196
    const/16 v15, 0x27

    .line 197
    .line 198
    if-eq v10, v15, :cond_e

    .line 199
    .line 200
    const/16 v15, 0x22

    .line 201
    .line 202
    if-ne v10, v15, :cond_f

    .line 203
    .line 204
    :cond_e
    if-ne v10, v9, :cond_f

    .line 205
    .line 206
    add-long/2addr v3, v13

    .line 207
    invoke-virtual {v8, v3, v4}, Lcom/ninja/engine/o0Oooo0;->OooOoOO(J)V

    .line 208
    .line 209
    .line 210
    add-int/lit8 v3, v5, -0x1

    .line 211
    .line 212
    int-to-long v3, v3

    .line 213
    invoke-virtual {v8, v3, v4}, Lcom/ninja/engine/o0Oooo0;->OooOo(J)V

    .line 214
    .line 215
    .line 216
    :cond_f
    invoke-virtual {v8}, Lcom/ninja/engine/o0Oooo0;->OooOo00()Z

    .line 217
    .line 218
    .line 219
    move-result v3

    .line 220
    if-nez v3, :cond_12

    .line 221
    .line 222
    if-eq v9, v11, :cond_10

    .line 223
    .line 224
    if-eq v9, v12, :cond_10

    .line 225
    .line 226
    const/16 v3, 0x2c

    .line 227
    .line 228
    if-eq v9, v3, :cond_10

    .line 229
    .line 230
    const/16 v3, 0x20

    .line 231
    .line 232
    if-eq v9, v3, :cond_10

    .line 233
    .line 234
    const/16 v3, 0x9

    .line 235
    .line 236
    if-eq v9, v3, :cond_10

    .line 237
    .line 238
    const/16 v3, 0xd

    .line 239
    .line 240
    if-eq v9, v3, :cond_10

    .line 241
    .line 242
    if-eq v9, v6, :cond_10

    .line 243
    .line 244
    const/16 v3, 0x3a

    .line 245
    .line 246
    if-ne v9, v3, :cond_12

    .line 247
    .line 248
    :cond_10
    add-int/lit8 v3, v5, -0x1

    .line 249
    .line 250
    int-to-long v3, v3

    .line 251
    invoke-virtual {v8, v3, v4}, Lcom/ninja/engine/o0Oooo0;->OooOo(J)V

    .line 252
    .line 253
    .line 254
    if-eq v9, v11, :cond_11

    .line 255
    .line 256
    if-ne v9, v12, :cond_12

    .line 257
    .line 258
    :cond_11
    invoke-virtual {v8}, Lcom/ninja/engine/o0Oooo0;->OooO0o()Lcom/ninja/engine/o0Oooo0;

    .line 259
    .line 260
    .line 261
    move-result-object v8

    .line 262
    invoke-virtual {v8, v3, v4}, Lcom/ninja/engine/o0Oooo0;->OooOo(J)V

    .line 263
    .line 264
    .line 265
    instance-of v9, v8, Lcom/ninja/engine/o0Oooo0o;

    .line 266
    .line 267
    if-eqz v9, :cond_12

    .line 268
    .line 269
    invoke-virtual {v8}, Lcom/ninja/engine/o0Oooo0;->OooO0o()Lcom/ninja/engine/o0Oooo0;

    .line 270
    .line 271
    .line 272
    move-result-object v8

    .line 273
    invoke-virtual {v8, v3, v4}, Lcom/ninja/engine/o0Oooo0;->OooOo(J)V

    .line 274
    .line 275
    .line 276
    :cond_12
    :goto_6
    invoke-virtual {v8}, Lcom/ninja/engine/o0Oooo0;->OooOo00()Z

    .line 277
    .line 278
    .line 279
    move-result v3

    .line 280
    if-eqz v3, :cond_14

    .line 281
    .line 282
    instance-of v3, v8, Lcom/ninja/engine/o0Oooo0o;

    .line 283
    .line 284
    if-eqz v3, :cond_13

    .line 285
    .line 286
    move-object v3, v8

    .line 287
    check-cast v3, Lcom/ninja/engine/o0Oooo0o;

    .line 288
    .line 289
    iget-object v3, v3, Lcom/ninja/engine/o0Ooo;->OooOoO:Ljava/util/ArrayList;

    .line 290
    .line 291
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 292
    .line 293
    .line 294
    move-result v3

    .line 295
    if-lez v3, :cond_14

    .line 296
    .line 297
    :cond_13
    invoke-virtual {v8}, Lcom/ninja/engine/o0Oooo0;->OooO0o()Lcom/ninja/engine/o0Oooo0;

    .line 298
    .line 299
    .line 300
    move-result-object v8

    .line 301
    :cond_14
    add-int/lit8 v5, v5, 0x1

    .line 302
    .line 303
    const/4 v3, 0x1

    .line 304
    const/4 v4, 0x0

    .line 305
    goto/16 :goto_2

    .line 306
    .line 307
    :cond_15
    :goto_7
    if-eqz v8, :cond_17

    .line 308
    .line 309
    invoke-virtual {v8}, Lcom/ninja/engine/o0Oooo0;->OooOo00()Z

    .line 310
    .line 311
    .line 312
    move-result v1

    .line 313
    if-nez v1, :cond_17

    .line 314
    .line 315
    instance-of v1, v8, Lcom/ninja/engine/o0Ooooo0;

    .line 316
    .line 317
    if-eqz v1, :cond_16

    .line 318
    .line 319
    iget-wide v3, v8, Lcom/ninja/engine/o0Oooo0;->OooOo00:J

    .line 320
    .line 321
    long-to-int v1, v3

    .line 322
    const/4 v3, 0x1

    .line 323
    add-int/2addr v1, v3

    .line 324
    int-to-long v4, v1

    .line 325
    invoke-virtual {v8, v4, v5}, Lcom/ninja/engine/o0Oooo0;->OooOoOO(J)V

    .line 326
    .line 327
    .line 328
    goto :goto_8

    .line 329
    :cond_16
    const/4 v3, 0x1

    .line 330
    :goto_8
    add-int/lit8 v1, v2, -0x1

    .line 331
    .line 332
    int-to-long v4, v1

    .line 333
    invoke-virtual {v8, v4, v5}, Lcom/ninja/engine/o0Oooo0;->OooOo(J)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v8}, Lcom/ninja/engine/o0Oooo0;->OooO0o()Lcom/ninja/engine/o0Oooo0;

    .line 337
    .line 338
    .line 339
    move-result-object v8

    .line 340
    goto :goto_7

    .line 341
    :cond_17
    sget-boolean v1, Lcom/ninja/engine/o0OoooOO;->OooO0Oo:Z

    .line 342
    .line 343
    if-eqz v1, :cond_18

    .line 344
    .line 345
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 346
    .line 347
    new-instance v2, Ljava/lang/StringBuilder;

    .line 348
    .line 349
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 350
    .line 351
    .line 352
    const-string v3, "Root: "

    .line 353
    .line 354
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    invoke-virtual {v7}, Lcom/ninja/engine/o0OoooO;->OooOoo()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    :cond_18
    return-object v7

    .line 372
    :cond_19
    new-instance v1, Lcom/ninja/engine/o0OoooOo;

    .line 373
    .line 374
    const-string v2, "invalid json content"

    .line 375
    .line 376
    const/4 v3, 0x0

    .line 377
    invoke-direct {v1, v2, v3}, Lcom/ninja/engine/o0OoooOo;-><init>(Ljava/lang/String;Lcom/ninja/engine/o0Oooo0;)V

    .line 378
    .line 379
    .line 380
    throw v1
.end method
