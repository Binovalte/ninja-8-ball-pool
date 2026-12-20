.class public Lcom/ninja/engine/o0O0oOoo;
.super Lcom/ninja/engine/ooO0OOO0;
.source "SourceFile"


# static fields
.field public static final o000OOO:I = 0x0

.field public static final o000OOo0:I = 0x1

.field public static final o000OOoO:I = 0x2

.field public static final o000Oo00:I = 0x3

.field public static final o000Oo0O:Z = true

.field public static final o000Oo0o:Z = false


# instance fields
.field public o000O:I

.field public o000OO00:Z

.field public o000OO0o:Z

.field public o0OoO0o:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/ooO0OOO0;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO00:Z

    iput v0, p0, Lcom/ninja/engine/o0O0oOoo;->o0OoO0o:I

    iput-boolean v0, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO0o:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/ooO0OOO0;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO00:Z

    iput v0, p0, Lcom/ninja/engine/o0O0oOoo;->o0OoO0o:I

    iput-boolean v0, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO0o:Z

    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oOO0;->o0000oOo(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public OooO0oO(Lcom/ninja/engine/o0O0OOo0;Z)V
    .locals 12

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    const/4 v1, 0x0

    aput-object v0, p2, v1

    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    const/4 v2, 0x2

    aput-object v0, p2, v2

    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    const/4 v3, 0x1

    aput-object v0, p2, v3

    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    const/4 v4, 0x3

    aput-object v0, p2, v4

    const/4 p2, 0x0

    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    array-length v5, v0

    if-ge p2, v5, :cond_0

    aget-object v0, v0, p2

    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0O0OOo0;->OooOOoo(Ljava/lang/Object;)Lcom/ninja/engine/bu;

    move-result-object v5

    iput-object v5, v0, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_0
    iget p2, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    if-ltz p2, :cond_1f

    const/4 v5, 0x4

    if-ge p2, v5, :cond_1f

    aget-object p2, v0, p2

    iget-boolean v0, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO0o:Z

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oOoo;->o000ooO()Z

    :cond_1
    iget-boolean v0, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO0o:Z

    if-eqz v0, :cond_6

    iput-boolean v1, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO0o:Z

    iget p2, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    if-eqz p2, :cond_4

    if-ne p2, v3, :cond_2

    goto :goto_2

    :cond_2
    if-eq p2, v2, :cond_3

    if-ne p2, v4, :cond_5

    :cond_3
    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget v0, p0, Lcom/ninja/engine/oO00oOO0;->OoooooO:I

    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/o0O0OOo0;->OooO0o(Lcom/ninja/engine/bu;I)V

    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget v0, p0, Lcom/ninja/engine/oO00oOO0;->OoooooO:I

    :goto_1
    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/o0O0OOo0;->OooO0o(Lcom/ninja/engine/bu;I)V

    goto :goto_3

    :cond_4
    :goto_2
    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget v0, p0, Lcom/ninja/engine/oO00oOO0;->Oooooo:I

    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/o0O0OOo0;->OooO0o(Lcom/ninja/engine/bu;I)V

    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget v0, p0, Lcom/ninja/engine/oO00oOO0;->Oooooo:I

    goto :goto_1

    :cond_5
    :goto_3
    return-void

    :cond_6
    const/4 v0, 0x0

    :goto_4
    iget v6, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oo:I

    if-ge v0, v6, :cond_c

    iget-object v6, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oO:[Lcom/ninja/engine/oO00oOO0;

    aget-object v6, v6, v0

    iget-boolean v7, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO00:Z

    if-nez v7, :cond_7

    invoke-virtual {v6}, Lcom/ninja/engine/oO00oOO0;->OooO0oo()Z

    move-result v7

    if-nez v7, :cond_7

    goto :goto_6

    :cond_7
    iget v7, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    if-eqz v7, :cond_8

    if-ne v7, v3, :cond_9

    :cond_8
    invoke-virtual {v6}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v7

    sget-object v8, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v7, v8, :cond_9

    iget-object v7, v6, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object v7, v7, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v7, :cond_9

    iget-object v7, v6, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    iget-object v7, v7, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v7, :cond_9

    :goto_5
    const/4 v0, 0x1

    goto :goto_7

    :cond_9
    iget v7, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    if-eq v7, v2, :cond_a

    if-ne v7, v4, :cond_b

    :cond_a
    invoke-virtual {v6}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v7

    sget-object v8, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v7, v8, :cond_b

    iget-object v7, v6, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    iget-object v7, v7, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v7, :cond_b

    iget-object v6, v6, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    iget-object v6, v6, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v6, :cond_b

    goto :goto_5

    :cond_b
    :goto_6
    add-int/lit8 v0, v0, 0x1

    goto :goto_4

    :cond_c
    const/4 v0, 0x0

    :goto_7
    iget-object v6, p0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    invoke-virtual {v6}, Lcom/ninja/engine/oOo00ooO;->OooOOO0()Z

    move-result v6

    if-nez v6, :cond_e

    iget-object v6, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    invoke-virtual {v6}, Lcom/ninja/engine/oOo00ooO;->OooOOO0()Z

    move-result v6

    if-eqz v6, :cond_d

    goto :goto_8

    :cond_d
    const/4 v6, 0x0

    goto :goto_9

    :cond_e
    :goto_8
    const/4 v6, 0x1

    :goto_9
    iget-object v7, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    invoke-virtual {v7}, Lcom/ninja/engine/oOo00ooO;->OooOOO0()Z

    move-result v7

    if-nez v7, :cond_10

    iget-object v7, p0, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    invoke-virtual {v7}, Lcom/ninja/engine/oOo00ooO;->OooOOO0()Z

    move-result v7

    if-eqz v7, :cond_f

    goto :goto_a

    :cond_f
    const/4 v7, 0x0

    goto :goto_b

    :cond_10
    :goto_a
    const/4 v7, 0x1

    :goto_b
    if-nez v0, :cond_15

    iget v8, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    if-nez v8, :cond_11

    if-nez v6, :cond_14

    :cond_11
    if-ne v8, v2, :cond_12

    if-nez v7, :cond_14

    :cond_12
    if-ne v8, v3, :cond_13

    if-nez v6, :cond_14

    :cond_13
    if-ne v8, v4, :cond_15

    if-eqz v7, :cond_15

    :cond_14
    const/4 v6, 0x1

    goto :goto_c

    :cond_15
    const/4 v6, 0x0

    :goto_c
    if-nez v6, :cond_16

    const/4 v6, 0x4

    goto :goto_d

    :cond_16
    const/4 v6, 0x5

    :goto_d
    const/4 v7, 0x0

    :goto_e
    iget v8, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oo:I

    if-ge v7, v8, :cond_1b

    iget-object v8, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oO:[Lcom/ninja/engine/oO00oOO0;

    aget-object v8, v8, v7

    iget-boolean v9, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO00:Z

    if-nez v9, :cond_17

    invoke-virtual {v8}, Lcom/ninja/engine/oO00oOO0;->OooO0oo()Z

    move-result v9

    if-nez v9, :cond_17

    goto :goto_12

    :cond_17
    iget-object v9, v8, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    iget v10, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    aget-object v9, v9, v10

    invoke-virtual {p1, v9}, Lcom/ninja/engine/o0O0OOo0;->OooOOoo(Ljava/lang/Object;)Lcom/ninja/engine/bu;

    move-result-object v9

    iget-object v8, v8, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    iget v10, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    aget-object v8, v8, v10

    iput-object v9, v8, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget-object v11, v8, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v11, :cond_18

    iget-object v11, v11, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    if-ne v11, p0, :cond_18

    iget v8, v8, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    goto :goto_f

    :cond_18
    const/4 v8, 0x0

    :goto_f
    if-eqz v10, :cond_1a

    if-ne v10, v2, :cond_19

    goto :goto_10

    :cond_19
    iget-object v10, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget v11, p0, Lcom/ninja/engine/o0O0oOoo;->o0OoO0o:I

    add-int/2addr v11, v8

    invoke-virtual {p1, v10, v9, v11, v0}, Lcom/ninja/engine/o0O0OOo0;->OooO0oO(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;IZ)V

    goto :goto_11

    :cond_1a
    :goto_10
    iget-object v10, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget v11, p0, Lcom/ninja/engine/o0O0oOoo;->o0OoO0o:I

    sub-int/2addr v11, v8

    invoke-virtual {p1, v10, v9, v11, v0}, Lcom/ninja/engine/o0O0OOo0;->OooO(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;IZ)V

    :goto_11
    iget-object v10, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget v11, p0, Lcom/ninja/engine/o0O0oOoo;->o0OoO0o:I

    add-int/2addr v11, v8

    invoke-virtual {p1, v10, v9, v11, v6}, Lcom/ninja/engine/o0O0OOo0;->OooO0o0(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)Lcom/ninja/engine/o00ooooO;

    :goto_12
    add-int/lit8 v7, v7, 0x1

    goto :goto_e

    :cond_1b
    iget p2, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    const/16 v0, 0x8

    if-nez p2, :cond_1c

    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget-object v2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object v2, v2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    invoke-virtual {p1, p2, v2, v1, v0}, Lcom/ninja/engine/o0O0OOo0;->OooO0o0(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)Lcom/ninja/engine/o00ooooO;

    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->Ooooo0o:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    invoke-virtual {p1, p2, v0, v1, v5}, Lcom/ninja/engine/o0O0OOo0;->OooO0o0(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)Lcom/ninja/engine/o00ooooO;

    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->Ooooo0o:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    :goto_13
    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    invoke-virtual {p1, p2, v0, v1, v1}, Lcom/ninja/engine/o0O0OOo0;->OooO0o0(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)Lcom/ninja/engine/o00ooooO;

    goto :goto_14

    :cond_1c
    if-ne p2, v3, :cond_1d

    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget-object v2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    iget-object v2, v2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    invoke-virtual {p1, p2, v2, v1, v0}, Lcom/ninja/engine/o0O0OOo0;->OooO0o0(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)Lcom/ninja/engine/o00ooooO;

    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->Ooooo0o:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    invoke-virtual {p1, p2, v0, v1, v5}, Lcom/ninja/engine/o0O0OOo0;->OooO0o0(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)Lcom/ninja/engine/o00ooooO;

    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->Ooooo0o:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    goto :goto_13

    :cond_1d
    if-ne p2, v2, :cond_1e

    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget-object v2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    iget-object v2, v2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    invoke-virtual {p1, p2, v2, v1, v0}, Lcom/ninja/engine/o0O0OOo0;->OooO0o0(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)Lcom/ninja/engine/o00ooooO;

    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->Ooooo0o:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    invoke-virtual {p1, p2, v0, v1, v5}, Lcom/ninja/engine/o0O0OOo0;->OooO0o0(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)Lcom/ninja/engine/o00ooooO;

    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->Ooooo0o:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    goto :goto_13

    :cond_1e
    if-ne p2, v4, :cond_1f

    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget-object v2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    iget-object v2, v2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    invoke-virtual {p1, p2, v2, v1, v0}, Lcom/ninja/engine/o0O0OOo0;->OooO0o0(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)Lcom/ninja/engine/o00ooooO;

    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->Ooooo0o:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    invoke-virtual {p1, p2, v0, v1, v5}, Lcom/ninja/engine/o0O0OOo0;->OooO0o0(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)Lcom/ninja/engine/o00ooooO;

    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->Ooooo0o:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    goto :goto_13

    :cond_1f
    :goto_14
    return-void
.end method

.method public OooO0oo()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public OooOOO(Lcom/ninja/engine/oO00oOO0;Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO00oOO0;",
            "Ljava/util/HashMap<",
            "Lcom/ninja/engine/oO00oOO0;",
            "Lcom/ninja/engine/oO00oOO0;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/ooO0OOO0;->OooOOO(Lcom/ninja/engine/oO00oOO0;Ljava/util/HashMap;)V

    .line 2
    .line 3
    .line 4
    check-cast p1, Lcom/ninja/engine/o0O0oOoo;

    .line 5
    .line 6
    iget p2, p1, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    .line 7
    .line 8
    iput p2, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    .line 9
    .line 10
    iget-boolean p2, p1, Lcom/ninja/engine/o0O0oOoo;->o000OO00:Z

    .line 11
    .line 12
    iput-boolean p2, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO00:Z

    .line 13
    .line 14
    iget p1, p1, Lcom/ninja/engine/o0O0oOoo;->o0OoO0o:I

    .line 15
    .line 16
    iput p1, p0, Lcom/ninja/engine/o0O0oOoo;->o0OoO0o:I

    .line 17
    .line 18
    return-void
.end method

.method public o00()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget v2, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oo:I

    .line 4
    .line 5
    if-ge v1, v2, :cond_5

    .line 6
    .line 7
    iget-object v2, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oO:[Lcom/ninja/engine/oO00oOO0;

    .line 8
    .line 9
    aget-object v2, v2, v1

    .line 10
    .line 11
    iget-boolean v3, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO00:Z

    .line 12
    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooO0oo()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_0
    iget v3, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    .line 23
    .line 24
    const/4 v4, 0x1

    .line 25
    if-eqz v3, :cond_3

    .line 26
    .line 27
    if-ne v3, v4, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 v5, 0x2

    .line 31
    if-eq v3, v5, :cond_2

    .line 32
    .line 33
    const/4 v5, 0x3

    .line 34
    if-ne v3, v5, :cond_4

    .line 35
    .line 36
    :cond_2
    invoke-virtual {v2, v4, v4}, Lcom/ninja/engine/oO00oOO0;->o000OOO(IZ)V

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_3
    :goto_1
    invoke-virtual {v2, v0, v4}, Lcom/ninja/engine/oO00oOO0;->o000OOO(IZ)V

    .line 41
    .line 42
    .line 43
    :cond_4
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_5
    return-void
.end method

.method public o00000()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO0o:Z

    .line 2
    .line 3
    return v0
.end method

.method public o00000O0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO0o:Z

    .line 2
    .line 3
    return v0
.end method

.method public o000ooO()Z
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x1

    .line 5
    :goto_0
    iget v4, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oo:I

    .line 6
    .line 7
    const/4 v5, 0x3

    .line 8
    const/4 v6, 0x2

    .line 9
    if-ge v2, v4, :cond_5

    .line 10
    .line 11
    iget-object v4, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oO:[Lcom/ninja/engine/oO00oOO0;

    .line 12
    .line 13
    aget-object v4, v4, v2

    .line 14
    .line 15
    iget-boolean v7, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO00:Z

    .line 16
    .line 17
    if-nez v7, :cond_0

    .line 18
    .line 19
    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->OooO0oo()Z

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    if-nez v7, :cond_0

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_0
    iget v7, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    .line 27
    .line 28
    if-eqz v7, :cond_1

    .line 29
    .line 30
    if-ne v7, v0, :cond_2

    .line 31
    .line 32
    :cond_1
    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->o00000()Z

    .line 33
    .line 34
    .line 35
    move-result v7

    .line 36
    if-nez v7, :cond_2

    .line 37
    .line 38
    :goto_1
    const/4 v3, 0x0

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    iget v7, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    .line 41
    .line 42
    if-eq v7, v6, :cond_3

    .line 43
    .line 44
    if-ne v7, v5, :cond_4

    .line 45
    .line 46
    :cond_3
    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->o00000O0()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-nez v4, :cond_4

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_4
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_5
    if-eqz v3, :cond_13

    .line 57
    .line 58
    if-lez v4, :cond_13

    .line 59
    .line 60
    const/4 v2, 0x0

    .line 61
    const/4 v3, 0x0

    .line 62
    :goto_3
    iget v4, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oo:I

    .line 63
    .line 64
    if-ge v1, v4, :cond_10

    .line 65
    .line 66
    iget-object v4, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oO:[Lcom/ninja/engine/oO00oOO0;

    .line 67
    .line 68
    aget-object v4, v4, v1

    .line 69
    .line 70
    iget-boolean v7, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO00:Z

    .line 71
    .line 72
    if-nez v7, :cond_6

    .line 73
    .line 74
    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->OooO0oo()Z

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    if-nez v7, :cond_6

    .line 79
    .line 80
    goto :goto_8

    .line 81
    :cond_6
    if-nez v3, :cond_b

    .line 82
    .line 83
    iget v3, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    .line 84
    .line 85
    if-nez v3, :cond_7

    .line 86
    .line 87
    sget-object v2, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo00:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 88
    .line 89
    :goto_4
    invoke-virtual {v4, v2}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    goto :goto_5

    .line 98
    :cond_7
    if-ne v3, v0, :cond_8

    .line 99
    .line 100
    sget-object v2, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0O:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_8
    if-ne v3, v6, :cond_9

    .line 104
    .line 105
    sget-object v2, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_9
    if-ne v3, v5, :cond_a

    .line 109
    .line 110
    sget-object v2, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0o:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_a
    :goto_5
    const/4 v3, 0x1

    .line 114
    :cond_b
    iget v7, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    .line 115
    .line 116
    if-nez v7, :cond_c

    .line 117
    .line 118
    sget-object v7, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo00:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 119
    .line 120
    :goto_6
    invoke-virtual {v4, v7}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    goto :goto_8

    .line 133
    :cond_c
    if-ne v7, v0, :cond_d

    .line 134
    .line 135
    sget-object v7, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0O:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 136
    .line 137
    :goto_7
    invoke-virtual {v4, v7}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    goto :goto_8

    .line 150
    :cond_d
    if-ne v7, v6, :cond_e

    .line 151
    .line 152
    sget-object v7, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 153
    .line 154
    goto :goto_6

    .line 155
    :cond_e
    if-ne v7, v5, :cond_f

    .line 156
    .line 157
    sget-object v7, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0o:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 158
    .line 159
    goto :goto_7

    .line 160
    :cond_f
    :goto_8
    add-int/lit8 v1, v1, 0x1

    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_10
    iget v1, p0, Lcom/ninja/engine/o0O0oOoo;->o0OoO0o:I

    .line 164
    .line 165
    add-int/2addr v2, v1

    .line 166
    iget v1, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    .line 167
    .line 168
    if-eqz v1, :cond_12

    .line 169
    .line 170
    if-ne v1, v0, :cond_11

    .line 171
    .line 172
    goto :goto_9

    .line 173
    :cond_11
    invoke-virtual {p0, v2, v2}, Lcom/ninja/engine/oO00oOO0;->o000O00(II)V

    .line 174
    .line 175
    .line 176
    goto :goto_a

    .line 177
    :cond_12
    :goto_9
    invoke-virtual {p0, v2, v2}, Lcom/ninja/engine/oO00oOO0;->o000Ooo(II)V

    .line 178
    .line 179
    .line 180
    :goto_a
    iput-boolean v0, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO0o:Z

    .line 181
    .line 182
    return v0

    .line 183
    :cond_13
    return v1
.end method

.method public o000ooOO()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO00:Z

    .line 2
    .line 3
    return v0
.end method

.method public o000ooo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    .line 2
    .line 3
    return v0
.end method

.method public o000ooo0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO00:Z

    .line 2
    .line 3
    return v0
.end method

.method public o000oooO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0O0oOoo;->o0OoO0o:I

    .line 2
    .line 3
    return v0
.end method

.method public o000oooo()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    if-eq v0, v2, :cond_0

    .line 10
    .line 11
    const/4 v2, 0x3

    .line 12
    if-eq v0, v2, :cond_0

    .line 13
    .line 14
    const/4 v0, -0x1

    .line 15
    return v0

    .line 16
    :cond_0
    return v1

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public o00O0000(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/o0O0oOoo;->o000OO00:Z

    .line 2
    .line 3
    return-void
.end method

.method public o00oOoo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/o0O0oOoo;->o0OoO0o:I

    .line 2
    .line 3
    return-void
.end method

.method public o0O0ooO(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/o0O0oOoo;->o000O:I

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "[Barrier] "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, " {"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/4 v1, 0x0

    .line 28
    :goto_0
    iget v2, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oo:I

    .line 29
    .line 30
    if-ge v1, v2, :cond_1

    .line 31
    .line 32
    iget-object v2, p0, Lcom/ninja/engine/ooO0OOO0;->o000O0oO:[Lcom/ninja/engine/oO00oOO0;

    .line 33
    .line 34
    aget-object v2, v2, v1

    .line 35
    .line 36
    if-lez v1, :cond_0

    .line 37
    .line 38
    new-instance v3, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v0, ", "

    .line 47
    .line 48
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    add-int/lit8 v1, v1, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v0, "}"

    .line 86
    .line 87
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    return-object v0
.end method
