.class public Lcom/ninja/engine/oOO0O0Oo;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooOO0:Z = true

.field public static final OooOO0O:Z = false


# instance fields
.field public OooO:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/Cn;",
            ">;"
        }
    .end annotation
.end field

.field public OooO00o:Lcom/ninja/engine/oO00oOO;

.field public OooO0O0:Z

.field public OooO0OO:Z

.field public OooO0Oo:Lcom/ninja/engine/oO00oOO;

.field public OooO0o:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/Cn;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0o0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/EI;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0oO:Lcom/ninja/engine/o0OOoooO$OooO0O0;

.field public OooO0oo:Lcom/ninja/engine/o0OOoooO$OooO00o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO00oOO;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0O0:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0OO:Z

    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0o0:Ljava/util/ArrayList;

    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0o:Ljava/util/ArrayList;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    iput-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0oO:Lcom/ninja/engine/o0OOoooO$OooO0O0;

    .line 25
    .line 26
    new-instance v0, Lcom/ninja/engine/o0OOoooO$OooO00o;

    .line 27
    .line 28
    invoke-direct {v0}, Lcom/ninja/engine/o0OOoooO$OooO00o;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0oo:Lcom/ninja/engine/o0OOoooO$OooO00o;

    .line 32
    .line 33
    new-instance v0, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO:Ljava/util/ArrayList;

    .line 39
    .line 40
    iput-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 41
    .line 42
    iput-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0Oo:Lcom/ninja/engine/oO00oOO;

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public OooO(ZI)Z
    .locals 9

    const/4 v0, 0x1

    and-int/2addr p1, v0

    .line 1
    iget-object v1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lcom/ninja/engine/oO00oOO0;->OooOoO(I)Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v1

    iget-object v3, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v3, v0}, Lcom/ninja/engine/oO00oOO0;->OooOoO(I)Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v3

    iget-object v4, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->o00Ooo()I

    move-result v4

    iget-object v5, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o00o0O()I

    move-result v5

    if-eqz p1, :cond_4

    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v1, v6, :cond_0

    if-ne v3, v6, :cond_4

    :cond_0
    iget-object v6, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0o0:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/ninja/engine/EI;

    iget v8, v7, Lcom/ninja/engine/EI;->OooO0o:I

    if-ne v8, p2, :cond_1

    invoke-virtual {v7}, Lcom/ninja/engine/EI;->OooOOOo()Z

    move-result v7

    if-nez v7, :cond_1

    const/4 p1, 0x0

    :cond_2
    if-nez p2, :cond_3

    if-eqz p1, :cond_4

    sget-object p1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v1, p1, :cond_4

    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    invoke-virtual {p1, v6}, Lcom/ninja/engine/oO00oOO0;->o000OO00(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {p0, p1, v2}, Lcom/ninja/engine/oOO0O0Oo;->OooO0o0(Lcom/ninja/engine/oO00oOO;I)I

    move-result v6

    invoke-virtual {p1, v6}, Lcom/ninja/engine/oO00oOO0;->o000o0o(I)V

    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v6, p1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v6, v6, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result p1

    :goto_0
    invoke-virtual {v6, p1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    goto :goto_1

    :cond_3
    if-eqz p1, :cond_4

    sget-object p1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v3, p1, :cond_4

    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    invoke-virtual {p1, v6}, Lcom/ninja/engine/oO00oOO0;->o000o0O(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oOO0O0Oo;->OooO0o0(Lcom/ninja/engine/oO00oOO;I)I

    move-result v6

    invoke-virtual {p1, v6}, Lcom/ninja/engine/oO00oOO0;->o000O0O0(I)V

    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v6, p1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v6, v6, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result p1

    goto :goto_0

    :cond_4
    :goto_1
    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    if-nez p2, :cond_6

    iget-object v5, p1, Lcom/ninja/engine/oO00oOO0;->Ooooo00:[Lcom/ninja/engine/oO00oOO0$OooO0O0;

    aget-object v5, v5, v2

    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v5, v6, :cond_5

    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0O:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v5, v6, :cond_7

    :cond_5
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result p1

    add-int/2addr p1, v4

    iget-object v5, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v5, v5, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v5, v5, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {v5, p1}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    iget-object v5, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v5, v5, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v5, v5, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    sub-int/2addr p1, v4

    invoke-virtual {v5, p1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    :goto_2
    const/4 p1, 0x1

    goto :goto_4

    :cond_6
    iget-object v4, p1, Lcom/ninja/engine/oO00oOO0;->Ooooo00:[Lcom/ninja/engine/oO00oOO0$OooO0O0;

    aget-object v4, v4, v0

    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v4, v6, :cond_8

    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0O:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v4, v6, :cond_7

    goto :goto_3

    :cond_7
    const/4 p1, 0x0

    goto :goto_4

    :cond_8
    :goto_3
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result p1

    add-int/2addr p1, v5

    iget-object v4, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v4, v4, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v4, v4, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {v4, p1}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    iget-object v4, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v4, v4, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v4, v4, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    sub-int/2addr p1, v5

    invoke-virtual {v4, p1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    goto :goto_2

    :goto_4
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0O0Oo;->OooOOoo()V

    iget-object v4, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0o0:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_b

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/EI;

    iget v6, v5, Lcom/ninja/engine/EI;->OooO0o:I

    if-eq v6, p2, :cond_9

    goto :goto_5

    :cond_9
    iget-object v6, v5, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v7, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    if-ne v6, v7, :cond_a

    iget-boolean v6, v5, Lcom/ninja/engine/EI;->OooO0oO:Z

    if-nez v6, :cond_a

    goto :goto_5

    :cond_a
    invoke-virtual {v5}, Lcom/ninja/engine/EI;->OooO0o0()V

    goto :goto_5

    :cond_b
    iget-object v4, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0o0:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_c
    :goto_6
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_11

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/EI;

    iget v6, v5, Lcom/ninja/engine/EI;->OooO0o:I

    if-eq v6, p2, :cond_d

    goto :goto_6

    :cond_d
    if-nez p1, :cond_e

    iget-object v6, v5, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v7, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    if-ne v6, v7, :cond_e

    goto :goto_6

    :cond_e
    iget-object v6, v5, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v6, v6, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez v6, :cond_f

    :goto_7
    const/4 v0, 0x0

    goto :goto_8

    :cond_f
    iget-object v6, v5, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v6, v6, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez v6, :cond_10

    goto :goto_7

    :cond_10
    instance-of v6, v5, Lcom/ninja/engine/o0o0OOo0;

    if-nez v6, :cond_c

    iget-object v5, v5, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v5, v5, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez v5, :cond_c

    goto :goto_7

    :cond_11
    :goto_8
    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {p1, v1}, Lcom/ninja/engine/oO00oOO0;->o000OO00(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {p1, v3}, Lcom/ninja/engine/oO00oOO0;->o000o0O(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    return v0
.end method

.method public final OooO00o(Lcom/ninja/engine/oOO0O0o0;IILcom/ninja/engine/oOO0O0o0;Ljava/util/ArrayList;Lcom/ninja/engine/Cn;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOO0O0o0;",
            "II",
            "Lcom/ninja/engine/oOO0O0o0;",
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/Cn;",
            ">;",
            "Lcom/ninja/engine/Cn;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0Oo:Lcom/ninja/engine/EI;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/ninja/engine/EI;->OooO0OO:Lcom/ninja/engine/Cn;

    .line 4
    .line 5
    if-nez v0, :cond_c

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 8
    .line 9
    iget-object v1, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 10
    .line 11
    if-eq p1, v1, :cond_c

    .line 12
    .line 13
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 14
    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    goto/16 :goto_6

    .line 18
    .line 19
    :cond_0
    if-nez p6, :cond_1

    .line 20
    .line 21
    new-instance p6, Lcom/ninja/engine/Cn;

    .line 22
    .line 23
    invoke-direct {p6, p1, p3}, Lcom/ninja/engine/Cn;-><init>(Lcom/ninja/engine/EI;I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p5, p6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    :cond_1
    iput-object p6, p1, Lcom/ninja/engine/EI;->OooO0OO:Lcom/ninja/engine/Cn;

    .line 30
    .line 31
    invoke-virtual {p6, p1}, Lcom/ninja/engine/Cn;->OooO00o(Lcom/ninja/engine/EI;)V

    .line 32
    .line 33
    .line 34
    iget-object p3, p1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 35
    .line 36
    iget-object p3, p3, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    :cond_2
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lcom/ninja/engine/oOO0O0OO;

    .line 53
    .line 54
    instance-of v1, v0, Lcom/ninja/engine/oOO0O0o0;

    .line 55
    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    move-object v1, v0

    .line 59
    check-cast v1, Lcom/ninja/engine/oOO0O0o0;

    .line 60
    .line 61
    const/4 v3, 0x0

    .line 62
    move-object v0, p0

    .line 63
    move v2, p2

    .line 64
    move-object v4, p4

    .line 65
    move-object v5, p5

    .line 66
    move-object v6, p6

    .line 67
    invoke-virtual/range {v0 .. v6}, Lcom/ninja/engine/oOO0O0Oo;->OooO00o(Lcom/ninja/engine/oOO0O0o0;IILcom/ninja/engine/oOO0O0o0;Ljava/util/ArrayList;Lcom/ninja/engine/Cn;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    iget-object p3, p1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 72
    .line 73
    iget-object p3, p3, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 74
    .line 75
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object p3

    .line 79
    :cond_4
    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_5

    .line 84
    .line 85
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Lcom/ninja/engine/oOO0O0OO;

    .line 90
    .line 91
    instance-of v1, v0, Lcom/ninja/engine/oOO0O0o0;

    .line 92
    .line 93
    if-eqz v1, :cond_4

    .line 94
    .line 95
    move-object v1, v0

    .line 96
    check-cast v1, Lcom/ninja/engine/oOO0O0o0;

    .line 97
    .line 98
    const/4 v3, 0x1

    .line 99
    move-object v0, p0

    .line 100
    move v2, p2

    .line 101
    move-object v4, p4

    .line 102
    move-object v5, p5

    .line 103
    move-object v6, p6

    .line 104
    invoke-virtual/range {v0 .. v6}, Lcom/ninja/engine/oOO0O0Oo;->OooO00o(Lcom/ninja/engine/oOO0O0o0;IILcom/ninja/engine/oOO0O0o0;Ljava/util/ArrayList;Lcom/ninja/engine/Cn;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_5
    const/4 p3, 0x1

    .line 109
    if-ne p2, p3, :cond_7

    .line 110
    .line 111
    instance-of v0, p1, Lcom/ninja/engine/aG;

    .line 112
    .line 113
    if-eqz v0, :cond_7

    .line 114
    .line 115
    move-object v0, p1

    .line 116
    check-cast v0, Lcom/ninja/engine/aG;

    .line 117
    .line 118
    iget-object v0, v0, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    .line 119
    .line 120
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 121
    .line 122
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    :cond_6
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_7

    .line 131
    .line 132
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    check-cast v0, Lcom/ninja/engine/oOO0O0OO;

    .line 137
    .line 138
    instance-of v1, v0, Lcom/ninja/engine/oOO0O0o0;

    .line 139
    .line 140
    if-eqz v1, :cond_6

    .line 141
    .line 142
    move-object v1, v0

    .line 143
    check-cast v1, Lcom/ninja/engine/oOO0O0o0;

    .line 144
    .line 145
    const/4 v3, 0x2

    .line 146
    move-object v0, p0

    .line 147
    move v2, p2

    .line 148
    move-object v4, p4

    .line 149
    move-object v5, p5

    .line 150
    move-object v6, p6

    .line 151
    invoke-virtual/range {v0 .. v6}, Lcom/ninja/engine/oOO0O0Oo;->OooO00o(Lcom/ninja/engine/oOO0O0o0;IILcom/ninja/engine/oOO0O0o0;Ljava/util/ArrayList;Lcom/ninja/engine/Cn;)V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_7
    iget-object v0, p1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 156
    .line 157
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 158
    .line 159
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    :goto_3
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    if-eqz v0, :cond_9

    .line 168
    .line 169
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    move-object v1, v0

    .line 174
    check-cast v1, Lcom/ninja/engine/oOO0O0o0;

    .line 175
    .line 176
    if-ne v1, p4, :cond_8

    .line 177
    .line 178
    iput-boolean p3, p6, Lcom/ninja/engine/Cn;->OooO0O0:Z

    .line 179
    .line 180
    :cond_8
    const/4 v3, 0x0

    .line 181
    move-object v0, p0

    .line 182
    move v2, p2

    .line 183
    move-object v4, p4

    .line 184
    move-object v5, p5

    .line 185
    move-object v6, p6

    .line 186
    invoke-virtual/range {v0 .. v6}, Lcom/ninja/engine/oOO0O0Oo;->OooO00o(Lcom/ninja/engine/oOO0O0o0;IILcom/ninja/engine/oOO0O0o0;Ljava/util/ArrayList;Lcom/ninja/engine/Cn;)V

    .line 187
    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_9
    iget-object v0, p1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 191
    .line 192
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 193
    .line 194
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    if-eqz v0, :cond_b

    .line 203
    .line 204
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    move-object v1, v0

    .line 209
    check-cast v1, Lcom/ninja/engine/oOO0O0o0;

    .line 210
    .line 211
    if-ne v1, p4, :cond_a

    .line 212
    .line 213
    iput-boolean p3, p6, Lcom/ninja/engine/Cn;->OooO0O0:Z

    .line 214
    .line 215
    :cond_a
    const/4 v3, 0x1

    .line 216
    move-object v0, p0

    .line 217
    move v2, p2

    .line 218
    move-object v4, p4

    .line 219
    move-object v5, p5

    .line 220
    move-object v6, p6

    .line 221
    invoke-virtual/range {v0 .. v6}, Lcom/ninja/engine/oOO0O0Oo;->OooO00o(Lcom/ninja/engine/oOO0O0o0;IILcom/ninja/engine/oOO0O0o0;Ljava/util/ArrayList;Lcom/ninja/engine/Cn;)V

    .line 222
    .line 223
    .line 224
    goto :goto_4

    .line 225
    :cond_b
    if-ne p2, p3, :cond_c

    .line 226
    .line 227
    instance-of p3, p1, Lcom/ninja/engine/aG;

    .line 228
    .line 229
    if-eqz p3, :cond_c

    .line 230
    .line 231
    check-cast p1, Lcom/ninja/engine/aG;

    .line 232
    .line 233
    iget-object p1, p1, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    .line 234
    .line 235
    iget-object p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 236
    .line 237
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 242
    .line 243
    .line 244
    move-result p3

    .line 245
    if-eqz p3, :cond_c

    .line 246
    .line 247
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object p3

    .line 251
    move-object v1, p3

    .line 252
    check-cast v1, Lcom/ninja/engine/oOO0O0o0;

    .line 253
    .line 254
    const/4 v3, 0x2

    .line 255
    move-object v0, p0

    .line 256
    move v2, p2

    .line 257
    move-object v4, p4

    .line 258
    move-object v5, p5

    .line 259
    move-object v6, p6

    .line 260
    :try_start_0
    invoke-virtual/range {v0 .. v6}, Lcom/ninja/engine/oOO0O0Oo;->OooO00o(Lcom/ninja/engine/oOO0O0o0;IILcom/ninja/engine/oOO0O0o0;Ljava/util/ArrayList;Lcom/ninja/engine/Cn;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 261
    .line 262
    .line 263
    goto :goto_5

    .line 264
    :catchall_0
    move-exception p1

    .line 265
    throw p1

    .line 266
    :cond_c
    :goto_6
    return-void
.end method

.method public final OooO0O0(Lcom/ninja/engine/oO00oOO;)Z
    .locals 16

    move-object/from16 v0, p1

    .line 1
    iget-object v1, v0, Lcom/ninja/engine/BI;->o000O0oO:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_26

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/oO00oOO0;

    iget-object v4, v2, Lcom/ninja/engine/oO00oOO0;->Ooooo00:[Lcom/ninja/engine/oO00oOO0$OooO0O0;

    aget-object v5, v4, v3

    const/4 v10, 0x1

    aget-object v4, v4, v10

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    move-result v6

    const/16 v7, 0x8

    if-ne v6, v7, :cond_1

    :goto_1
    iput-boolean v10, v2, Lcom/ninja/engine/oO00oOO0;->OooO00o:Z

    goto :goto_0

    :cond_1
    iget v6, v2, Lcom/ninja/engine/oO00oOO0;->OooOoo0:F

    const/high16 v11, 0x3f800000    # 1.0f

    const/4 v7, 0x2

    cmpg-float v6, v6, v11

    if-gez v6, :cond_2

    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v5, v6, :cond_2

    iput v7, v2, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    :cond_2
    iget v6, v2, Lcom/ninja/engine/oO00oOO0;->OooOooo:F

    cmpg-float v6, v6, v11

    if-gez v6, :cond_3

    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v4, v6, :cond_3

    iput v7, v2, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    :cond_3
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    move-result v6

    const/4 v8, 0x0

    const/4 v9, 0x3

    cmpl-float v6, v6, v8

    if-lez v6, :cond_9

    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v5, v6, :cond_5

    sget-object v8, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v4, v8, :cond_4

    sget-object v8, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v4, v8, :cond_5

    :cond_4
    iput v9, v2, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    goto :goto_3

    :cond_5
    if-ne v4, v6, :cond_7

    sget-object v8, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v5, v8, :cond_6

    sget-object v8, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v5, v8, :cond_7

    :cond_6
    :goto_2
    iput v9, v2, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    goto :goto_3

    :cond_7
    if-ne v5, v6, :cond_9

    if-ne v4, v6, :cond_9

    iget v6, v2, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    if-nez v6, :cond_8

    iput v9, v2, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    :cond_8
    iget v6, v2, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    if-nez v6, :cond_9

    goto :goto_2

    :cond_9
    :goto_3
    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v5, v6, :cond_b

    iget v8, v2, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    if-ne v8, v10, :cond_b

    iget-object v8, v2, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object v8, v8, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v8, :cond_a

    iget-object v8, v2, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    iget-object v8, v8, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-nez v8, :cond_b

    :cond_a
    sget-object v5, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    :cond_b
    move-object v8, v5

    if-ne v4, v6, :cond_d

    iget v5, v2, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    if-ne v5, v10, :cond_d

    iget-object v5, v2, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v5, :cond_c

    iget-object v5, v2, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-nez v5, :cond_d

    :cond_c
    sget-object v4, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    :cond_d
    move-object v12, v4

    iget-object v4, v2, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iput-object v8, v4, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    iget v5, v2, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    iput v5, v4, Lcom/ninja/engine/EI;->OooO00o:I

    iget-object v4, v2, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iput-object v12, v4, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    iget v13, v2, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    iput v13, v4, Lcom/ninja/engine/EI;->OooO00o:I

    sget-object v4, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0O:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v8, v4, :cond_e

    sget-object v14, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v8, v14, :cond_e

    sget-object v14, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v8, v14, :cond_f

    :cond_e
    if-eq v12, v4, :cond_23

    sget-object v14, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v12, v14, :cond_23

    sget-object v14, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v12, v14, :cond_f

    goto/16 :goto_c

    :cond_f
    const/high16 v14, 0x3f000000    # 0.5f

    if-ne v8, v6, :cond_17

    sget-object v15, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v12, v15, :cond_10

    sget-object v11, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v12, v11, :cond_17

    :cond_10
    if-ne v5, v9, :cond_12

    if-ne v12, v15, :cond_11

    const/4 v7, 0x0

    const/4 v9, 0x0

    move-object/from16 v4, p0

    move-object v5, v2

    move-object v6, v15

    move-object v8, v15

    invoke-virtual/range {v4 .. v9}, Lcom/ninja/engine/oOO0O0Oo;->OooOOo(Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oO00oOO0$OooO0O0;ILcom/ninja/engine/oO00oOO0$OooO0O0;I)V

    :cond_11
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v9

    int-to-float v3, v9

    iget v4, v2, Lcom/ninja/engine/oO00oOO0;->OooooOo:F

    mul-float v3, v3, v4

    add-float/2addr v3, v14

    float-to-int v7, v3

    :goto_4
    sget-object v8, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    :goto_5
    move-object/from16 v4, p0

    move-object v5, v2

    move-object v6, v8

    :goto_6
    invoke-virtual/range {v4 .. v9}, Lcom/ninja/engine/oOO0O0Oo;->OooOOo(Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oO00oOO0$OooO0O0;ILcom/ninja/engine/oO00oOO0$OooO0O0;I)V

    iget-object v3, v2, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v3, v3, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v4

    invoke-virtual {v3, v4}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    iget-object v3, v2, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v3, v3, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v4

    invoke-virtual {v3, v4}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    goto/16 :goto_1

    :cond_12
    if-ne v5, v10, :cond_13

    const/4 v7, 0x0

    const/4 v9, 0x0

    move-object/from16 v4, p0

    move-object v5, v2

    move-object v6, v15

    move-object v8, v12

    invoke-virtual/range {v4 .. v9}, Lcom/ninja/engine/oOO0O0Oo;->OooOOo(Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oO00oOO0$OooO0O0;ILcom/ninja/engine/oO00oOO0$OooO0O0;I)V

    iget-object v3, v2, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v3, v3, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v2

    :goto_7
    iput v2, v3, Lcom/ninja/engine/oOO0oO0O;->OooOOO0:I

    goto/16 :goto_0

    :cond_13
    if-ne v5, v7, :cond_15

    iget-object v11, v0, Lcom/ninja/engine/oO00oOO0;->Ooooo00:[Lcom/ninja/engine/oO00oOO0$OooO0O0;

    aget-object v11, v11, v3

    sget-object v15, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v11, v15, :cond_14

    if-ne v11, v4, :cond_17

    :cond_14
    iget v3, v2, Lcom/ninja/engine/oO00oOO0;->OooOoo0:F

    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v4

    int-to-float v4, v4

    mul-float v3, v3, v4

    add-float/2addr v3, v14

    float-to-int v7, v3

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v9

    :goto_8
    move-object/from16 v4, p0

    move-object v5, v2

    move-object v6, v15

    :goto_9
    move-object v8, v12

    goto :goto_6

    :cond_15
    iget-object v11, v2, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v7, v11, v3

    iget-object v7, v7, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v7, :cond_16

    aget-object v7, v11, v10

    iget-object v7, v7, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-nez v7, :cond_17

    :cond_16
    const/4 v7, 0x0

    const/4 v9, 0x0

    goto :goto_8

    :cond_17
    if-ne v12, v6, :cond_20

    sget-object v11, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v8, v11, :cond_18

    sget-object v7, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v8, v7, :cond_20

    :cond_18
    if-ne v13, v9, :cond_1b

    if-ne v8, v11, :cond_19

    const/4 v7, 0x0

    const/4 v9, 0x0

    move-object/from16 v4, p0

    move-object v5, v2

    move-object v6, v11

    move-object v8, v11

    invoke-virtual/range {v4 .. v9}, Lcom/ninja/engine/oOO0O0Oo;->OooOOo(Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oO00oOO0$OooO0O0;ILcom/ninja/engine/oO00oOO0$OooO0O0;I)V

    :cond_19
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v7

    iget v3, v2, Lcom/ninja/engine/oO00oOO0;->OooooOo:F

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOoo0()I

    move-result v4

    const/4 v5, -0x1

    if-ne v4, v5, :cond_1a

    const/high16 v4, 0x3f800000    # 1.0f

    div-float v3, v4, v3

    :cond_1a
    int-to-float v4, v7

    mul-float v4, v4, v3

    add-float/2addr v4, v14

    float-to-int v9, v4

    goto/16 :goto_4

    :cond_1b
    if-ne v13, v10, :cond_1c

    const/4 v7, 0x0

    const/4 v9, 0x0

    move-object/from16 v4, p0

    move-object v5, v2

    move-object v6, v8

    move-object v8, v11

    invoke-virtual/range {v4 .. v9}, Lcom/ninja/engine/oOO0O0Oo;->OooOOo(Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oO00oOO0$OooO0O0;ILcom/ninja/engine/oO00oOO0$OooO0O0;I)V

    :goto_a
    iget-object v3, v2, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v3, v3, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v2

    goto :goto_7

    :cond_1c
    const/4 v7, 0x2

    if-ne v13, v7, :cond_1e

    iget-object v7, v0, Lcom/ninja/engine/oO00oOO0;->Ooooo00:[Lcom/ninja/engine/oO00oOO0$OooO0O0;

    aget-object v7, v7, v10

    sget-object v9, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v7, v9, :cond_1d

    if-ne v7, v4, :cond_20

    :cond_1d
    iget v3, v2, Lcom/ninja/engine/oO00oOO0;->OooOooo:F

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v7

    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v4

    int-to-float v4, v4

    mul-float v3, v3, v4

    add-float/2addr v3, v14

    float-to-int v3, v3

    move-object/from16 v4, p0

    move-object v5, v2

    move-object v6, v8

    move-object v8, v9

    move v9, v3

    goto/16 :goto_6

    :cond_1e
    iget-object v4, v2, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    const/4 v7, 0x2

    aget-object v15, v4, v7

    iget-object v7, v15, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v7, :cond_1f

    aget-object v4, v4, v9

    iget-object v4, v4, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-nez v4, :cond_20

    :cond_1f
    const/4 v7, 0x0

    const/4 v9, 0x0

    move-object/from16 v4, p0

    move-object v5, v2

    move-object v6, v11

    goto/16 :goto_9

    :cond_20
    if-ne v8, v6, :cond_0

    if-ne v12, v6, :cond_0

    if-eq v5, v10, :cond_22

    if-ne v13, v10, :cond_21

    goto :goto_b

    :cond_21
    const/4 v4, 0x2

    if-ne v13, v4, :cond_0

    if-ne v5, v4, :cond_0

    iget-object v4, v0, Lcom/ninja/engine/oO00oOO0;->Ooooo00:[Lcom/ninja/engine/oO00oOO0$OooO0O0;

    aget-object v3, v4, v3

    sget-object v8, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v3, v8, :cond_0

    aget-object v3, v4, v10

    if-ne v3, v8, :cond_0

    iget v3, v2, Lcom/ninja/engine/oO00oOO0;->OooOoo0:F

    iget v4, v2, Lcom/ninja/engine/oO00oOO0;->OooOooo:F

    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v5

    int-to-float v5, v5

    mul-float v3, v3, v5

    add-float/2addr v3, v14

    float-to-int v7, v3

    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v3

    int-to-float v3, v3

    mul-float v4, v4, v3

    add-float/2addr v4, v14

    float-to-int v9, v4

    goto/16 :goto_5

    :cond_22
    :goto_b
    sget-object v8, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    const/4 v7, 0x0

    const/4 v9, 0x0

    move-object/from16 v4, p0

    move-object v5, v2

    move-object v6, v8

    invoke-virtual/range {v4 .. v9}, Lcom/ninja/engine/oOO0O0Oo;->OooOOo(Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oO00oOO0$OooO0O0;ILcom/ninja/engine/oO00oOO0$OooO0O0;I)V

    iget-object v3, v2, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v3, v3, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v4

    iput v4, v3, Lcom/ninja/engine/oOO0oO0O;->OooOOO0:I

    goto/16 :goto_a

    :cond_23
    :goto_c
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v3

    if-ne v8, v4, :cond_24

    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v3

    iget-object v5, v2, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    sub-int/2addr v3, v5

    iget-object v5, v2, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    iget v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    sub-int/2addr v3, v5

    sget-object v5, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move v7, v3

    move-object v6, v5

    goto :goto_d

    :cond_24
    move v7, v3

    move-object v6, v8

    :goto_d
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v3

    if-ne v12, v4, :cond_25

    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v3

    iget-object v4, v2, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    iget v4, v4, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    sub-int/2addr v3, v4

    iget-object v4, v2, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    iget v4, v4, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    sub-int/2addr v3, v4

    sget-object v4, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move v9, v3

    move-object v8, v4

    goto :goto_e

    :cond_25
    move v9, v3

    move-object v8, v12

    :goto_e
    move-object/from16 v4, p0

    move-object v5, v2

    goto/16 :goto_6

    :cond_26
    return v3
.end method

.method public OooO0OO()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0o0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oOO0O0Oo;->OooO0Oo(Ljava/util/ArrayList;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    sput v0, Lcom/ninja/engine/Cn;->OooOO0O:I

    .line 13
    .line 14
    iget-object v1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 15
    .line 16
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/oOO0O0Oo;->OooOO0O(Lcom/ninja/engine/EI;ILjava/util/ArrayList;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 24
    .line 25
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    iget-object v3, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO:Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-virtual {p0, v1, v2, v3}, Lcom/ninja/engine/oOO0O0Oo;->OooOO0O(Lcom/ninja/engine/EI;ILjava/util/ArrayList;)V

    .line 31
    .line 32
    .line 33
    iput-boolean v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0O0:Z

    .line 34
    .line 35
    return-void
.end method

.method public OooO0Oo(Ljava/util/ArrayList;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/EI;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0Oo:Lcom/ninja/engine/oO00oOO;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/ooOO00O0;->OooO0o()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0Oo:Lcom/ninja/engine/oO00oOO;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/ninja/engine/aG;->OooO0o()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0Oo:Lcom/ninja/engine/oO00oOO;

    .line 19
    .line 20
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0Oo:Lcom/ninja/engine/oO00oOO;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0Oo:Lcom/ninja/engine/oO00oOO;

    .line 33
    .line 34
    iget-object v0, v0, Lcom/ninja/engine/BI;->o000O0oO:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x0

    .line 41
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_8

    .line 46
    .line 47
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, Lcom/ninja/engine/oO00oOO0;

    .line 52
    .line 53
    instance-of v3, v2, Lcom/ninja/engine/oo0oooOO;

    .line 54
    .line 55
    if-eqz v3, :cond_1

    .line 56
    .line 57
    new-instance v3, Lcom/ninja/engine/oo0oooO;

    .line 58
    .line 59
    invoke-direct {v3, v2}, Lcom/ninja/engine/oo0oooO;-><init>(Lcom/ninja/engine/oO00oOO0;)V

    .line 60
    .line 61
    .line 62
    :goto_1
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o0O0O00()Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-eqz v3, :cond_4

    .line 71
    .line 72
    iget-object v3, v2, Lcom/ninja/engine/oO00oOO0;->OooO0OO:Lcom/ninja/engine/o0o0OOo0;

    .line 73
    .line 74
    if-nez v3, :cond_2

    .line 75
    .line 76
    new-instance v3, Lcom/ninja/engine/o0o0OOo0;

    .line 77
    .line 78
    const/4 v4, 0x0

    .line 79
    invoke-direct {v3, v2, v4}, Lcom/ninja/engine/o0o0OOo0;-><init>(Lcom/ninja/engine/oO00oOO0;I)V

    .line 80
    .line 81
    .line 82
    iput-object v3, v2, Lcom/ninja/engine/oO00oOO0;->OooO0OO:Lcom/ninja/engine/o0o0OOo0;

    .line 83
    .line 84
    :cond_2
    if-nez v1, :cond_3

    .line 85
    .line 86
    new-instance v1, Ljava/util/HashSet;

    .line 87
    .line 88
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 89
    .line 90
    .line 91
    :cond_3
    iget-object v3, v2, Lcom/ninja/engine/oO00oOO0;->OooO0OO:Lcom/ninja/engine/o0o0OOo0;

    .line 92
    .line 93
    invoke-virtual {v1, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_4
    iget-object v3, v2, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 98
    .line 99
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    :goto_2
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o000000()Z

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-eqz v3, :cond_7

    .line 107
    .line 108
    iget-object v3, v2, Lcom/ninja/engine/oO00oOO0;->OooO0Oo:Lcom/ninja/engine/o0o0OOo0;

    .line 109
    .line 110
    if-nez v3, :cond_5

    .line 111
    .line 112
    new-instance v3, Lcom/ninja/engine/o0o0OOo0;

    .line 113
    .line 114
    const/4 v4, 0x1

    .line 115
    invoke-direct {v3, v2, v4}, Lcom/ninja/engine/o0o0OOo0;-><init>(Lcom/ninja/engine/oO00oOO0;I)V

    .line 116
    .line 117
    .line 118
    iput-object v3, v2, Lcom/ninja/engine/oO00oOO0;->OooO0Oo:Lcom/ninja/engine/o0o0OOo0;

    .line 119
    .line 120
    :cond_5
    if-nez v1, :cond_6

    .line 121
    .line 122
    new-instance v1, Ljava/util/HashSet;

    .line 123
    .line 124
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 125
    .line 126
    .line 127
    :cond_6
    iget-object v3, v2, Lcom/ninja/engine/oO00oOO0;->OooO0Oo:Lcom/ninja/engine/o0o0OOo0;

    .line 128
    .line 129
    invoke-virtual {v1, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_7
    iget-object v3, v2, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 134
    .line 135
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    :goto_3
    instance-of v3, v2, Lcom/ninja/engine/ooO0OOO0;

    .line 139
    .line 140
    if-eqz v3, :cond_0

    .line 141
    .line 142
    new-instance v3, Lcom/ninja/engine/ooO0OO;

    .line 143
    .line 144
    invoke-direct {v3, v2}, Lcom/ninja/engine/ooO0OO;-><init>(Lcom/ninja/engine/oO00oOO0;)V

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_8
    if-eqz v1, :cond_9

    .line 149
    .line 150
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 151
    .line 152
    .line 153
    :cond_9
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_a

    .line 162
    .line 163
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    check-cast v1, Lcom/ninja/engine/EI;

    .line 168
    .line 169
    invoke-virtual {v1}, Lcom/ninja/engine/EI;->OooO0o()V

    .line 170
    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_a
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    if-eqz v0, :cond_c

    .line 182
    .line 183
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    check-cast v0, Lcom/ninja/engine/EI;

    .line 188
    .line 189
    iget-object v1, v0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 190
    .line 191
    iget-object v2, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0Oo:Lcom/ninja/engine/oO00oOO;

    .line 192
    .line 193
    if-ne v1, v2, :cond_b

    .line 194
    .line 195
    goto :goto_5

    .line 196
    :cond_b
    invoke-virtual {v0}, Lcom/ninja/engine/EI;->OooO0Oo()V

    .line 197
    .line 198
    .line 199
    goto :goto_5

    .line 200
    :cond_c
    return-void
.end method

.method public OooO0o(Lcom/ninja/engine/oO00oOO0$OooO0O0;Lcom/ninja/engine/oO00oOO0$OooO0O0;)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0O0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0O0Oo;->OooO0OO()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/ninja/engine/BI;->o000O0oO:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    const/4 v2, 0x0

    .line 18
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    const/4 v4, 0x1

    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Lcom/ninja/engine/oO00oOO0;

    .line 30
    .line 31
    iget-object v5, v3, Lcom/ninja/engine/oO00oOO0;->OooO0oO:[Z

    .line 32
    .line 33
    aput-boolean v4, v5, v1

    .line 34
    .line 35
    aput-boolean v4, v5, v4

    .line 36
    .line 37
    instance-of v3, v3, Lcom/ninja/engine/o0O0oOoo;

    .line 38
    .line 39
    if-eqz v3, :cond_0

    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    if-nez v2, :cond_4

    .line 44
    .line 45
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO:Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_4

    .line 56
    .line 57
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Lcom/ninja/engine/Cn;

    .line 62
    .line 63
    sget-object v3, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 64
    .line 65
    if-ne p1, v3, :cond_2

    .line 66
    .line 67
    const/4 v5, 0x1

    .line 68
    goto :goto_2

    .line 69
    :cond_2
    const/4 v5, 0x0

    .line 70
    :goto_2
    if-ne p2, v3, :cond_3

    .line 71
    .line 72
    const/4 v3, 0x1

    .line 73
    goto :goto_3

    .line 74
    :cond_3
    const/4 v3, 0x0

    .line 75
    :goto_3
    invoke-virtual {v2, v5, v3}, Lcom/ninja/engine/Cn;->OooO0Oo(ZZ)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_4
    return-void
.end method

.method public final OooO0o0(Lcom/ninja/engine/oO00oOO;I)I
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v3, v0, :cond_0

    .line 11
    .line 12
    iget-object v4, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    check-cast v4, Lcom/ninja/engine/Cn;

    .line 19
    .line 20
    invoke-virtual {v4, p1, p2}, Lcom/ninja/engine/Cn;->OooO0O0(Lcom/ninja/engine/oO00oOO;I)J

    .line 21
    .line 22
    .line 23
    move-result-wide v4

    .line 24
    invoke-static {v1, v2, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    long-to-int p1, v1

    .line 32
    return p1
.end method

.method public OooO0oO(Z)Z
    .locals 9

    const/4 v0, 0x1

    and-int/2addr p1, v0

    .line 1
    iget-boolean v1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0O0:Z

    const/4 v2, 0x0

    if-nez v1, :cond_0

    iget-boolean v1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0OO:Z

    if-eqz v1, :cond_2

    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v1, v1, Lcom/ninja/engine/BI;->o000O0oO:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v3}, Lcom/ninja/engine/oO00oOO0;->OooOOo0()V

    iput-boolean v2, v3, Lcom/ninja/engine/oO00oOO0;->OooO00o:Z

    iget-object v4, v3, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    invoke-virtual {v4}, Lcom/ninja/engine/ooOO00O0;->OooOOO()V

    iget-object v3, v3, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    invoke-virtual {v3}, Lcom/ninja/engine/aG;->OooOOO()V

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OooOOo0()V

    iget-object v1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iput-boolean v2, v1, Lcom/ninja/engine/oO00oOO0;->OooO00o:Z

    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    invoke-virtual {v1}, Lcom/ninja/engine/ooOO00O0;->OooOOO()V

    iget-object v1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    invoke-virtual {v1}, Lcom/ninja/engine/aG;->OooOOO()V

    iput-boolean v2, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0OO:Z

    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0Oo:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {p0, v1}, Lcom/ninja/engine/oOO0O0Oo;->OooO0O0(Lcom/ninja/engine/oO00oOO;)Z

    move-result v1

    if-eqz v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v1, v2}, Lcom/ninja/engine/oO00oOO0;->o000oOoo(I)V

    iget-object v1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v1, v2}, Lcom/ninja/engine/oO00oOO0;->o000oo00(I)V

    iget-object v1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v1, v2}, Lcom/ninja/engine/oO00oOO0;->OooOoO(I)Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v1

    iget-object v3, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v3, v0}, Lcom/ninja/engine/oO00oOO0;->OooOoO(I)Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v3

    iget-boolean v4, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0O0:Z

    if-eqz v4, :cond_4

    invoke-virtual {p0}, Lcom/ninja/engine/oOO0O0Oo;->OooO0OO()V

    :cond_4
    iget-object v4, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->o00Ooo()I

    move-result v4

    iget-object v5, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o00o0O()I

    move-result v5

    iget-object v6, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v6, v6, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v6, v6, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {v6, v4}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    iget-object v6, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v6, v6, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v6, v6, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {v6, v5}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    invoke-virtual {p0}, Lcom/ninja/engine/oOO0O0Oo;->OooOOoo()V

    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v1, v6, :cond_5

    if-ne v3, v6, :cond_9

    :cond_5
    if-eqz p1, :cond_7

    iget-object v6, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0o0:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_6
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/ninja/engine/EI;

    invoke-virtual {v7}, Lcom/ninja/engine/EI;->OooOOOo()Z

    move-result v7

    if-nez v7, :cond_6

    const/4 p1, 0x0

    :cond_7
    if-eqz p1, :cond_8

    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v1, v6, :cond_8

    iget-object v6, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    sget-object v7, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    invoke-virtual {v6, v7}, Lcom/ninja/engine/oO00oOO0;->o000OO00(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    iget-object v6, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {p0, v6, v2}, Lcom/ninja/engine/oOO0O0Oo;->OooO0o0(Lcom/ninja/engine/oO00oOO;I)I

    move-result v7

    invoke-virtual {v6, v7}, Lcom/ninja/engine/oO00oOO0;->o000o0o(I)V

    iget-object v6, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v7, v6, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v7, v7, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v6}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v6

    invoke-virtual {v7, v6}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    :cond_8
    if-eqz p1, :cond_9

    sget-object p1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v3, p1, :cond_9

    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    invoke-virtual {p1, v6}, Lcom/ninja/engine/oO00oOO0;->o000o0O(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oOO0O0Oo;->OooO0o0(Lcom/ninja/engine/oO00oOO;I)I

    move-result v6

    invoke-virtual {p1, v6}, Lcom/ninja/engine/oO00oOO0;->o000O0O0(I)V

    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v6, p1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v6, v6, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result p1

    invoke-virtual {v6, p1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    :cond_9
    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v6, p1, Lcom/ninja/engine/oO00oOO0;->Ooooo00:[Lcom/ninja/engine/oO00oOO0$OooO0O0;

    aget-object v6, v6, v2

    sget-object v7, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v6, v7, :cond_b

    sget-object v8, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0O:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v6, v8, :cond_a

    goto :goto_1

    :cond_a
    const/4 p1, 0x0

    goto :goto_2

    :cond_b
    :goto_1
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result p1

    add-int/2addr p1, v4

    iget-object v6, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v6, v6, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v6, v6, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {v6, p1}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    iget-object v6, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v6, v6, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v6, v6, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    sub-int/2addr p1, v4

    invoke-virtual {v6, p1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    invoke-virtual {p0}, Lcom/ninja/engine/oOO0O0Oo;->OooOOoo()V

    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v4, p1, Lcom/ninja/engine/oO00oOO0;->Ooooo00:[Lcom/ninja/engine/oO00oOO0$OooO0O0;

    aget-object v4, v4, v0

    if-eq v4, v7, :cond_c

    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0O:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v4, v6, :cond_d

    :cond_c
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result p1

    add-int/2addr p1, v5

    iget-object v4, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v4, v4, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v4, v4, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {v4, p1}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    iget-object v4, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    iget-object v4, v4, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v4, v4, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    sub-int/2addr p1, v5

    invoke-virtual {v4, p1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    :cond_d
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0O0Oo;->OooOOoo()V

    const/4 p1, 0x1

    :goto_2
    iget-object v4, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0o0:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_f

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/EI;

    iget-object v6, v5, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v7, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    if-ne v6, v7, :cond_e

    iget-boolean v6, v5, Lcom/ninja/engine/EI;->OooO0oO:Z

    if-nez v6, :cond_e

    goto :goto_3

    :cond_e
    invoke-virtual {v5}, Lcom/ninja/engine/EI;->OooO0o0()V

    goto :goto_3

    :cond_f
    iget-object v4, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0o0:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_10
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_14

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/EI;

    if-nez p1, :cond_11

    iget-object v6, v5, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v7, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    if-ne v6, v7, :cond_11

    goto :goto_4

    :cond_11
    iget-object v6, v5, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v6, v6, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez v6, :cond_12

    :goto_5
    const/4 v0, 0x0

    goto :goto_6

    :cond_12
    iget-object v6, v5, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v6, v6, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez v6, :cond_13

    instance-of v6, v5, Lcom/ninja/engine/oo0oooO;

    if-nez v6, :cond_13

    goto :goto_5

    :cond_13
    iget-object v6, v5, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v6, v6, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez v6, :cond_10

    instance-of v6, v5, Lcom/ninja/engine/o0o0OOo0;

    if-nez v6, :cond_10

    instance-of v5, v5, Lcom/ninja/engine/oo0oooO;

    if-nez v5, :cond_10

    goto :goto_5

    :cond_14
    :goto_6
    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {p1, v1}, Lcom/ninja/engine/oO00oOO0;->o000OO00(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {p1, v3}, Lcom/ninja/engine/oO00oOO0;->o000o0O(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    return v0
.end method

.method public OooO0oo(Z)Z
    .locals 4

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0O0:Z

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 7
    .line 8
    iget-object p1, p1, Lcom/ninja/engine/BI;->o000O0oO:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/ninja/engine/oO00oOO0;

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OooOOo0()V

    .line 27
    .line 28
    .line 29
    iput-boolean v0, v1, Lcom/ninja/engine/oO00oOO0;->OooO00o:Z

    .line 30
    .line 31
    iget-object v2, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 32
    .line 33
    iget-object v3, v2, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 34
    .line 35
    iput-boolean v0, v3, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 36
    .line 37
    iput-boolean v0, v2, Lcom/ninja/engine/EI;->OooO0oO:Z

    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/ninja/engine/ooOO00O0;->OooOOO()V

    .line 40
    .line 41
    .line 42
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 43
    .line 44
    iget-object v2, v1, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 45
    .line 46
    iput-boolean v0, v2, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 47
    .line 48
    iput-boolean v0, v1, Lcom/ninja/engine/EI;->OooO0oO:Z

    .line 49
    .line 50
    invoke-virtual {v1}, Lcom/ninja/engine/aG;->OooOOO()V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOOo0()V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 60
    .line 61
    iput-boolean v0, p1, Lcom/ninja/engine/oO00oOO0;->OooO00o:Z

    .line 62
    .line 63
    iget-object p1, p1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 64
    .line 65
    iget-object v1, p1, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 66
    .line 67
    iput-boolean v0, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 68
    .line 69
    iput-boolean v0, p1, Lcom/ninja/engine/EI;->OooO0oO:Z

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/ninja/engine/ooOO00O0;->OooOOO()V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 75
    .line 76
    iget-object p1, p1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 77
    .line 78
    iget-object v1, p1, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 79
    .line 80
    iput-boolean v0, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 81
    .line 82
    iput-boolean v0, p1, Lcom/ninja/engine/EI;->OooO0oO:Z

    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/ninja/engine/aG;->OooOOO()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0O0Oo;->OooO0OO()V

    .line 88
    .line 89
    .line 90
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0Oo:Lcom/ninja/engine/oO00oOO;

    .line 91
    .line 92
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOO0O0Oo;->OooO0O0(Lcom/ninja/engine/oO00oOO;)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_2

    .line 97
    .line 98
    return v0

    .line 99
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oO00oOO0;->o000oOoo(I)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 105
    .line 106
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oO00oOO0;->o000oo00(I)V

    .line 107
    .line 108
    .line 109
    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 110
    .line 111
    iget-object p1, p1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 112
    .line 113
    iget-object p1, p1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 114
    .line 115
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    .line 116
    .line 117
    .line 118
    iget-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 119
    .line 120
    iget-object p1, p1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 121
    .line 122
    iget-object p1, p1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 123
    .line 124
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    .line 125
    .line 126
    .line 127
    const/4 p1, 0x1

    .line 128
    return p1
.end method

.method public final OooOO0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0o0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "digraph {\n"

    .line 8
    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lcom/ninja/engine/EI;

    .line 20
    .line 21
    invoke-virtual {p0, v2, v1}, Lcom/ninja/engine/oOO0O0Oo;->OooOOO0(Lcom/ninja/engine/EI;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v1, "\n}\n"

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 44
    .line 45
    new-instance v2, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v3, "content:<<\n"

    .line 51
    .line 52
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v0, "\n>>"

    .line 59
    .line 60
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public final OooOO0O(Lcom/ninja/engine/EI;ILjava/util/ArrayList;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/EI;",
            "I",
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/Cn;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/ninja/engine/oOO0O0OO;

    .line 20
    .line 21
    instance-of v2, v1, Lcom/ninja/engine/oOO0O0o0;

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    move-object v4, v1

    .line 26
    check-cast v4, Lcom/ninja/engine/oOO0O0o0;

    .line 27
    .line 28
    iget-object v7, p1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 29
    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    move-object v3, p0

    .line 33
    move v5, p2

    .line 34
    move-object v8, p3

    .line 35
    invoke-virtual/range {v3 .. v9}, Lcom/ninja/engine/oOO0O0Oo;->OooO00o(Lcom/ninja/engine/oOO0O0o0;IILcom/ninja/engine/oOO0O0o0;Ljava/util/ArrayList;Lcom/ninja/engine/Cn;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    instance-of v2, v1, Lcom/ninja/engine/EI;

    .line 40
    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    check-cast v1, Lcom/ninja/engine/EI;

    .line 44
    .line 45
    iget-object v3, v1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 46
    .line 47
    iget-object v6, p1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 48
    .line 49
    const/4 v8, 0x0

    .line 50
    const/4 v5, 0x0

    .line 51
    move-object v2, p0

    .line 52
    move v4, p2

    .line 53
    move-object v7, p3

    .line 54
    invoke-virtual/range {v2 .. v8}, Lcom/ninja/engine/oOO0O0Oo;->OooO00o(Lcom/ninja/engine/oOO0O0o0;IILcom/ninja/engine/oOO0O0o0;Ljava/util/ArrayList;Lcom/ninja/engine/Cn;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    iget-object v0, p1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 59
    .line 60
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_5

    .line 71
    .line 72
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Lcom/ninja/engine/oOO0O0OO;

    .line 77
    .line 78
    instance-of v2, v1, Lcom/ninja/engine/oOO0O0o0;

    .line 79
    .line 80
    if-eqz v2, :cond_4

    .line 81
    .line 82
    move-object v4, v1

    .line 83
    check-cast v4, Lcom/ninja/engine/oOO0O0o0;

    .line 84
    .line 85
    iget-object v7, p1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 86
    .line 87
    const/4 v9, 0x0

    .line 88
    const/4 v6, 0x1

    .line 89
    move-object v3, p0

    .line 90
    move v5, p2

    .line 91
    move-object v8, p3

    .line 92
    invoke-virtual/range {v3 .. v9}, Lcom/ninja/engine/oOO0O0Oo;->OooO00o(Lcom/ninja/engine/oOO0O0o0;IILcom/ninja/engine/oOO0O0o0;Ljava/util/ArrayList;Lcom/ninja/engine/Cn;)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_4
    instance-of v2, v1, Lcom/ninja/engine/EI;

    .line 97
    .line 98
    if-eqz v2, :cond_3

    .line 99
    .line 100
    check-cast v1, Lcom/ninja/engine/EI;

    .line 101
    .line 102
    iget-object v3, v1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 103
    .line 104
    iget-object v6, p1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 105
    .line 106
    const/4 v8, 0x0

    .line 107
    const/4 v5, 0x1

    .line 108
    move-object v2, p0

    .line 109
    move v4, p2

    .line 110
    move-object v7, p3

    .line 111
    invoke-virtual/range {v2 .. v8}, Lcom/ninja/engine/oOO0O0Oo;->OooO00o(Lcom/ninja/engine/oOO0O0o0;IILcom/ninja/engine/oOO0O0o0;Ljava/util/ArrayList;Lcom/ninja/engine/Cn;)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_5
    const/4 v0, 0x1

    .line 116
    if-ne p2, v0, :cond_7

    .line 117
    .line 118
    check-cast p1, Lcom/ninja/engine/aG;

    .line 119
    .line 120
    iget-object p1, p1, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    .line 121
    .line 122
    iget-object p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 123
    .line 124
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    :cond_6
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-eqz v0, :cond_7

    .line 133
    .line 134
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    check-cast v0, Lcom/ninja/engine/oOO0O0OO;

    .line 139
    .line 140
    instance-of v1, v0, Lcom/ninja/engine/oOO0O0o0;

    .line 141
    .line 142
    if-eqz v1, :cond_6

    .line 143
    .line 144
    move-object v3, v0

    .line 145
    check-cast v3, Lcom/ninja/engine/oOO0O0o0;

    .line 146
    .line 147
    const/4 v6, 0x0

    .line 148
    const/4 v8, 0x0

    .line 149
    const/4 v5, 0x2

    .line 150
    move-object v2, p0

    .line 151
    move v4, p2

    .line 152
    move-object v7, p3

    .line 153
    invoke-virtual/range {v2 .. v8}, Lcom/ninja/engine/oOO0O0Oo;->OooO00o(Lcom/ninja/engine/oOO0O0o0;IILcom/ninja/engine/oOO0O0o0;Ljava/util/ArrayList;Lcom/ninja/engine/Cn;)V

    .line 154
    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_7
    return-void
.end method

.method public final OooOO0o(Lcom/ninja/engine/o0o0OOo0;Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    iget v0, p1, Lcom/ninja/engine/EI;->OooO0o:I

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "subgraph "

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "cluster_"

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    iget-object v2, p1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 16
    .line 17
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    const-string v2, "_h"

    .line 27
    .line 28
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    const-string v2, "_v"

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    const-string v2, " {\n"

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object p1, p1, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-string v2, ""

    .line 47
    .line 48
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Lcom/ninja/engine/EI;

    .line 59
    .line 60
    iget-object v4, v3, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 61
    .line 62
    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    if-nez v0, :cond_1

    .line 70
    .line 71
    const-string v4, "_HORIZONTAL"

    .line 72
    .line 73
    :goto_3
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_1
    const-string v4, "_VERTICAL"

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :goto_4
    const-string v4, ";\n"

    .line 81
    .line 82
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, v3, v2}, Lcom/ninja/engine/oOO0O0Oo;->OooOOO0(Lcom/ninja/engine/EI;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    goto :goto_2

    .line 90
    :cond_2
    const-string p1, "}\n"

    .line 91
    .line 92
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    new-instance p1, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    return-object p1
.end method

.method public final OooOOO(Lcom/ninja/engine/oOO0O0o0;ZLjava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p3, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_5

    .line 17
    .line 18
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/ninja/engine/oOO0O0o0;

    .line 23
    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v3, "\n"

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/ninja/engine/oOO0O0o0;->OooO0Oo()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    new-instance v4, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v2, " -> "

    .line 54
    .line 55
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Lcom/ninja/engine/oOO0O0o0;->OooO0Oo()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iget v2, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    .line 70
    .line 71
    if-gtz v2, :cond_0

    .line 72
    .line 73
    if-nez p2, :cond_0

    .line 74
    .line 75
    iget-object v2, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0Oo:Lcom/ninja/engine/EI;

    .line 76
    .line 77
    instance-of v2, v2, Lcom/ninja/engine/ooO0OO;

    .line 78
    .line 79
    if-eqz v2, :cond_4

    .line 80
    .line 81
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    const-string v1, "["

    .line 90
    .line 91
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    iget v2, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    .line 99
    .line 100
    if-lez v2, :cond_1

    .line 101
    .line 102
    new-instance v2, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v1, "label=\""

    .line 111
    .line 112
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    iget v1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    .line 116
    .line 117
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v1, "\""

    .line 121
    .line 122
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    if-eqz p2, :cond_1

    .line 130
    .line 131
    new-instance v2, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string v1, ","

    .line 140
    .line 141
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    :cond_1
    if-eqz p2, :cond_2

    .line 149
    .line 150
    new-instance v2, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    const-string v1, " style=dashed "

    .line 159
    .line 160
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    :cond_2
    iget-object v2, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0Oo:Lcom/ninja/engine/EI;

    .line 168
    .line 169
    instance-of v2, v2, Lcom/ninja/engine/ooO0OO;

    .line 170
    .line 171
    if-eqz v2, :cond_3

    .line 172
    .line 173
    new-instance v2, Ljava/lang/StringBuilder;

    .line 174
    .line 175
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    const-string v1, " style=bold,color=gray "

    .line 182
    .line 183
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    :cond_3
    new-instance v2, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    const-string v1, "]"

    .line 199
    .line 200
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    :cond_4
    new-instance v2, Ljava/lang/StringBuilder;

    .line 208
    .line 209
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    goto/16 :goto_0

    .line 226
    .line 227
    :cond_5
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    return-object p1
.end method

.method public final OooOOO0(Lcom/ninja/engine/EI;Ljava/lang/String;)Ljava/lang/String;
    .locals 9

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    instance-of v3, p1, Lcom/ninja/engine/ooO0OO;

    if-nez v3, :cond_0

    iget-object v3, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v3, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v3, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v3, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_0

    return-object p2

    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOO0O0Oo;->OooOo00(Lcom/ninja/engine/EI;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/oOO0O0Oo;->OooOOo0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;)Z

    move-result v3

    invoke-virtual {p0, v0, v3, p2}, Lcom/ninja/engine/oOO0O0Oo;->OooOOO(Lcom/ninja/engine/oOO0O0o0;ZLjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, v1, v3, p2}, Lcom/ninja/engine/oOO0O0Oo;->OooOOO(Lcom/ninja/engine/oOO0O0o0;ZLjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    instance-of v4, p1, Lcom/ninja/engine/aG;

    if-eqz v4, :cond_1

    move-object v5, p1

    check-cast v5, Lcom/ninja/engine/aG;

    iget-object v5, v5, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {p0, v5, v3, p2}, Lcom/ninja/engine/oOO0O0Oo;->OooOOO(Lcom/ninja/engine/oOO0O0o0;ZLjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    :cond_1
    instance-of v3, p1, Lcom/ninja/engine/ooOO00O0;

    const/4 v5, 0x0

    const-string v6, " -> "

    const-string v7, "\n"

    if-nez v3, :cond_7

    instance-of v3, p1, Lcom/ninja/engine/o0o0OOo0;

    if-eqz v3, :cond_2

    move-object v8, p1

    check-cast v8, Lcom/ninja/engine/o0o0OOo0;

    iget v8, v8, Lcom/ninja/engine/EI;->OooO0o:I

    if-nez v8, :cond_2

    goto/16 :goto_5

    :cond_2
    if-nez v4, :cond_3

    if-eqz v3, :cond_b

    move-object v3, p1

    check-cast v3, Lcom/ninja/engine/o0o0OOo0;

    iget v3, v3, Lcom/ninja/engine/EI;->OooO0o:I

    const/4 v4, 0x1

    if-ne v3, v4, :cond_b

    :cond_3
    iget-object v3, p1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v3}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v3

    sget-object v4, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v3, v4, :cond_5

    sget-object v4, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v3, v4, :cond_4

    goto :goto_1

    :cond_4
    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v3, v0, :cond_b

    iget-object v0, p1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    move-result v0

    cmpl-float v0, v0, v5

    if-lez v0, :cond_b

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "_VERTICAL -> "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "_HORIZONTAL;\n"

    :goto_0
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/16 :goto_7

    :cond_5
    :goto_1
    iget-object v3, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_6

    iget-object v3, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_6

    :goto_2
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lcom/ninja/engine/oOO0O0o0;->OooO0Oo()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lcom/ninja/engine/oOO0O0o0;->OooO0Oo()Ljava/lang/String;

    move-result-object v0

    :goto_3
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/16 :goto_7

    :cond_6
    iget-object v3, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_b

    iget-object v3, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_b

    :goto_4
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lcom/ninja/engine/oOO0O0o0;->OooO0Oo()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Lcom/ninja/engine/oOO0O0o0;->OooO0Oo()Ljava/lang/String;

    move-result-object v0

    goto :goto_3

    :cond_7
    :goto_5
    iget-object v3, p1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v3}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v3

    sget-object v4, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v3, v4, :cond_9

    sget-object v4, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v3, v4, :cond_8

    goto :goto_6

    :cond_8
    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v3, v0, :cond_b

    iget-object v0, p1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    move-result v0

    cmpl-float v0, v0, v5

    if-lez v0, :cond_b

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "_HORIZONTAL -> "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "_VERTICAL;\n"

    goto/16 :goto_0

    :cond_9
    :goto_6
    iget-object v3, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_a

    iget-object v3, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_a

    goto/16 :goto_2

    :cond_a
    iget-object v3, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_b

    iget-object v3, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_b

    goto :goto_4

    :cond_b
    :goto_7
    instance-of v0, p1, Lcom/ninja/engine/o0o0OOo0;

    if-eqz v0, :cond_c

    check-cast p1, Lcom/ninja/engine/o0o0OOo0;

    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oOO0O0Oo;->OooOO0o(Lcom/ninja/engine/o0o0OOo0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_c
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public OooOOOO()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0O0:Z

    .line 3
    .line 4
    return-void
.end method

.method public OooOOOo()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0OO:Z

    .line 3
    .line 4
    return-void
.end method

.method public final OooOOo(Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oO00oOO0$OooO0O0;ILcom/ninja/engine/oO00oOO0$OooO0O0;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0oo:Lcom/ninja/engine/o0OOoooO$OooO00o;

    .line 2
    .line 3
    iput-object p2, v0, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooO00o:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 4
    .line 5
    iput-object p4, v0, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooO0O0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 6
    .line 7
    iput p3, v0, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooO0OO:I

    .line 8
    .line 9
    iput p5, v0, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooO0Oo:I

    .line 10
    .line 11
    iget-object p2, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0oO:Lcom/ninja/engine/o0OOoooO$OooO0O0;

    .line 12
    .line 13
    invoke-interface {p2, p1, v0}, Lcom/ninja/engine/o0OOoooO$OooO0O0;->OooO0O0(Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO00o;)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0oo:Lcom/ninja/engine/o0OOoooO$OooO00o;

    .line 17
    .line 18
    iget p2, p2, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooO0o0:I

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO00oOO0;->o000o0o(I)V

    .line 21
    .line 22
    .line 23
    iget-object p2, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0oo:Lcom/ninja/engine/o0OOoooO$OooO00o;

    .line 24
    .line 25
    iget p2, p2, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooO0o:I

    .line 26
    .line 27
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO00oOO0;->o000O0O0(I)V

    .line 28
    .line 29
    .line 30
    iget-object p2, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0oo:Lcom/ninja/engine/o0OOoooO$OooO00o;

    .line 31
    .line 32
    iget-boolean p2, p2, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooO0oo:Z

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO00oOO0;->o000OO0O(Z)V

    .line 35
    .line 36
    .line 37
    iget-object p2, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0oo:Lcom/ninja/engine/o0OOoooO$OooO00o;

    .line 38
    .line 39
    iget p2, p2, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooO0oO:I

    .line 40
    .line 41
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO00oOO0;->o0000o(I)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final OooOOo0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;)Z
    .locals 4

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Lcom/ninja/engine/oOO0O0o0;

    .line 20
    .line 21
    if-eq v3, p2, :cond_0

    .line 22
    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object p2, p2, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    const/4 v0, 0x0

    .line 33
    :cond_2
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_3

    .line 38
    .line 39
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Lcom/ninja/engine/oOO0O0o0;

    .line 44
    .line 45
    if-eq v3, p1, :cond_2

    .line 46
    .line 47
    add-int/lit8 v0, v0, 0x1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    if-lez v2, :cond_4

    .line 51
    .line 52
    if-lez v0, :cond_4

    .line 53
    .line 54
    const/4 v1, 0x1

    .line 55
    :cond_4
    return v1
.end method

.method public OooOOoo()V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/BI;->o000O0oO:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_b

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/ninja/engine/oO00oOO0;

    .line 20
    .line 21
    iget-boolean v2, v1, Lcom/ninja/engine/oO00oOO0;->OooO00o:Z

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object v2, v1, Lcom/ninja/engine/oO00oOO0;->Ooooo00:[Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    aget-object v8, v2, v3

    .line 30
    .line 31
    const/4 v9, 0x1

    .line 32
    aget-object v10, v2, v9

    .line 33
    .line 34
    iget v2, v1, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    .line 35
    .line 36
    iget v4, v1, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    .line 37
    .line 38
    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 39
    .line 40
    if-eq v8, v6, :cond_3

    .line 41
    .line 42
    sget-object v5, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 43
    .line 44
    if-ne v8, v5, :cond_2

    .line 45
    .line 46
    if-ne v2, v9, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    const/4 v2, 0x0

    .line 50
    goto :goto_2

    .line 51
    :cond_3
    :goto_1
    const/4 v2, 0x1

    .line 52
    :goto_2
    if-eq v10, v6, :cond_4

    .line 53
    .line 54
    sget-object v5, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 55
    .line 56
    if-ne v10, v5, :cond_5

    .line 57
    .line 58
    if-ne v4, v9, :cond_5

    .line 59
    .line 60
    :cond_4
    const/4 v3, 0x1

    .line 61
    :cond_5
    iget-object v4, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 62
    .line 63
    iget-object v4, v4, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 64
    .line 65
    iget-boolean v5, v4, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 66
    .line 67
    iget-object v7, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 68
    .line 69
    iget-object v7, v7, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 70
    .line 71
    iget-boolean v11, v7, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 72
    .line 73
    if-eqz v5, :cond_6

    .line 74
    .line 75
    if-eqz v11, :cond_6

    .line 76
    .line 77
    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 78
    .line 79
    iget v5, v4, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 80
    .line 81
    iget v7, v7, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 82
    .line 83
    move-object v2, p0

    .line 84
    move-object v3, v1

    .line 85
    move-object v4, v6

    .line 86
    invoke-virtual/range {v2 .. v7}, Lcom/ninja/engine/oOO0O0Oo;->OooOOo(Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oO00oOO0$OooO0O0;ILcom/ninja/engine/oO00oOO0$OooO0O0;I)V

    .line 87
    .line 88
    .line 89
    :goto_3
    iput-boolean v9, v1, Lcom/ninja/engine/oO00oOO0;->OooO00o:Z

    .line 90
    .line 91
    goto :goto_6

    .line 92
    :cond_6
    if-eqz v5, :cond_8

    .line 93
    .line 94
    if-eqz v3, :cond_8

    .line 95
    .line 96
    sget-object v5, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 97
    .line 98
    iget v8, v4, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 99
    .line 100
    iget v7, v7, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 101
    .line 102
    move-object v2, p0

    .line 103
    move-object v3, v1

    .line 104
    move-object v4, v5

    .line 105
    move v5, v8

    .line 106
    invoke-virtual/range {v2 .. v7}, Lcom/ninja/engine/oOO0O0Oo;->OooOOo(Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oO00oOO0$OooO0O0;ILcom/ninja/engine/oO00oOO0$OooO0O0;I)V

    .line 107
    .line 108
    .line 109
    sget-object v2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 110
    .line 111
    if-ne v10, v2, :cond_7

    .line 112
    .line 113
    iget-object v2, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 114
    .line 115
    iget-object v2, v2, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 116
    .line 117
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    :goto_4
    iput v3, v2, Lcom/ninja/engine/oOO0oO0O;->OooOOO0:I

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_7
    iget-object v2, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 125
    .line 126
    iget-object v2, v2, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 127
    .line 128
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    :goto_5
    invoke-virtual {v2, v3}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    .line 133
    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_8
    if-eqz v11, :cond_a

    .line 137
    .line 138
    if-eqz v2, :cond_a

    .line 139
    .line 140
    iget v5, v4, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 141
    .line 142
    sget-object v10, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 143
    .line 144
    iget v7, v7, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 145
    .line 146
    move-object v2, p0

    .line 147
    move-object v3, v1

    .line 148
    move-object v4, v6

    .line 149
    move-object v6, v10

    .line 150
    invoke-virtual/range {v2 .. v7}, Lcom/ninja/engine/oOO0O0Oo;->OooOOo(Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oO00oOO0$OooO0O0;ILcom/ninja/engine/oO00oOO0$OooO0O0;I)V

    .line 151
    .line 152
    .line 153
    sget-object v2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 154
    .line 155
    if-ne v8, v2, :cond_9

    .line 156
    .line 157
    iget-object v2, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 158
    .line 159
    iget-object v2, v2, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 160
    .line 161
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 162
    .line 163
    .line 164
    move-result v3

    .line 165
    goto :goto_4

    .line 166
    :cond_9
    iget-object v2, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 167
    .line 168
    iget-object v2, v2, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 169
    .line 170
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    goto :goto_5

    .line 175
    :cond_a
    :goto_6
    iget-boolean v2, v1, Lcom/ninja/engine/oO00oOO0;->OooO00o:Z

    .line 176
    .line 177
    if-eqz v2, :cond_0

    .line 178
    .line 179
    iget-object v2, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 180
    .line 181
    iget-object v2, v2, Lcom/ninja/engine/aG;->OooOO0o:Lcom/ninja/engine/oOO0oO0O;

    .line 182
    .line 183
    if-eqz v2, :cond_0

    .line 184
    .line 185
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OooOo00()I

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    invoke-virtual {v2, v1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    .line 190
    .line 191
    .line 192
    goto/16 :goto_0

    .line 193
    .line 194
    :cond_b
    return-void
.end method

.method public OooOo0(Lcom/ninja/engine/o0OOoooO$OooO0O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOO0O0Oo;->OooO0oO:Lcom/ninja/engine/o0OOoooO$OooO0O0;

    .line 2
    .line 3
    return-void
.end method

.method public final OooOo00(Lcom/ninja/engine/EI;)Ljava/lang/String;
    .locals 9

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/aG;

    .line 2
    .line 3
    iget-object v1, p1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v3, p1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v3}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v3}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    :goto_0
    iget-object v4, p1, Lcom/ninja/engine/EI;->OooO0OO:Lcom/ninja/engine/Cn;

    .line 28
    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    const-string v5, "_HORIZONTAL"

    .line 32
    .line 33
    :goto_1
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_1
    const-string v5, "_VERTICAL"

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :goto_2
    const-string v5, " [shape=none, label=<"

    .line 41
    .line 42
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v5, "<TABLE BORDER=\"0\" CELLSPACING=\"0\" CELLPADDING=\"2\">"

    .line 46
    .line 47
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v5, "  <TR>"

    .line 51
    .line 52
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v5, " BGCOLOR=\"green\""

    .line 56
    .line 57
    const-string v6, "    <TD "

    .line 58
    .line 59
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v7, p1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 63
    .line 64
    iget-boolean v7, v7, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 65
    .line 66
    if-nez v0, :cond_3

    .line 67
    .line 68
    if-eqz v7, :cond_2

    .line 69
    .line 70
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    :cond_2
    const-string v7, " PORT=\"LEFT\" BORDER=\"1\">L</TD>"

    .line 74
    .line 75
    :goto_3
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_3
    if-eqz v7, :cond_4

    .line 80
    .line 81
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    :cond_4
    const-string v7, " PORT=\"TOP\" BORDER=\"1\">T</TD>"

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :goto_4
    const-string v7, "    <TD BORDER=\"1\" "

    .line 88
    .line 89
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    iget-object v7, p1, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 93
    .line 94
    iget-boolean v7, v7, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 95
    .line 96
    if-eqz v7, :cond_5

    .line 97
    .line 98
    iget-object v8, p1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 99
    .line 100
    iget-boolean v8, v8, Lcom/ninja/engine/oO00oOO0;->OooO00o:Z

    .line 101
    .line 102
    if-nez v8, :cond_5

    .line 103
    .line 104
    const-string v7, " BGCOLOR=\"green\" "

    .line 105
    .line 106
    :goto_5
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    goto :goto_6

    .line 110
    :cond_5
    if-eqz v7, :cond_6

    .line 111
    .line 112
    const-string v7, " BGCOLOR=\"lightgray\" "

    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_6
    iget-object v7, p1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 116
    .line 117
    iget-boolean v7, v7, Lcom/ninja/engine/oO00oOO0;->OooO00o:Z

    .line 118
    .line 119
    if-eqz v7, :cond_7

    .line 120
    .line 121
    const-string v7, " BGCOLOR=\"yellow\" "

    .line 122
    .line 123
    goto :goto_5

    .line 124
    :cond_7
    :goto_6
    sget-object v7, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 125
    .line 126
    if-ne v3, v7, :cond_8

    .line 127
    .line 128
    const-string v3, "style=\"dashed\""

    .line 129
    .line 130
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    :cond_8
    const-string v3, ">"

    .line 134
    .line 135
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    if-eqz v4, :cond_9

    .line 142
    .line 143
    const-string v1, " ["

    .line 144
    .line 145
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    iget v1, v4, Lcom/ninja/engine/Cn;->OooO0o:I

    .line 149
    .line 150
    add-int/lit8 v1, v1, 0x1

    .line 151
    .line 152
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    const-string v1, "/"

    .line 156
    .line 157
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    sget v1, Lcom/ninja/engine/Cn;->OooOO0O:I

    .line 161
    .line 162
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    const-string v1, "]"

    .line 166
    .line 167
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    :cond_9
    const-string v1, " </TD>"

    .line 171
    .line 172
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    if-nez v0, :cond_b

    .line 179
    .line 180
    iget-object p1, p1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 181
    .line 182
    iget-boolean p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 183
    .line 184
    if-eqz p1, :cond_a

    .line 185
    .line 186
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    :cond_a
    const-string p1, " PORT=\"RIGHT\" BORDER=\"1\">R</TD>"

    .line 190
    .line 191
    :goto_7
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    goto :goto_8

    .line 195
    :cond_b
    move-object v0, p1

    .line 196
    check-cast v0, Lcom/ninja/engine/aG;

    .line 197
    .line 198
    iget-object v0, v0, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    .line 199
    .line 200
    iget-boolean v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 201
    .line 202
    if-eqz v0, :cond_c

    .line 203
    .line 204
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    :cond_c
    const-string v0, " PORT=\"BASELINE\" BORDER=\"1\">b</TD>"

    .line 208
    .line 209
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    iget-object p1, p1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 216
    .line 217
    iget-boolean p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 218
    .line 219
    if-eqz p1, :cond_d

    .line 220
    .line 221
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    :cond_d
    const-string p1, " PORT=\"BOTTOM\" BORDER=\"1\">B</TD>"

    .line 225
    .line 226
    goto :goto_7

    .line 227
    :goto_8
    const-string p1, "  </TR></TABLE>"

    .line 228
    .line 229
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    const-string p1, ">];\n"

    .line 233
    .line 234
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    return-object p1
.end method
