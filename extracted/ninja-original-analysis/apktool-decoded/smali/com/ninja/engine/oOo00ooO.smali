.class public Lcom/ninja/engine/oOo00ooO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oOo00ooO$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOO0:Z = false

.field public static final OooOO0O:I = -0x80000000


# instance fields
.field public OooO:Lcom/ninja/engine/bu;

.field public OooO00o:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Lcom/ninja/engine/oOo00ooO;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0O0:I

.field public OooO0OO:Z

.field public final OooO0Oo:Lcom/ninja/engine/oO00oOO0;

.field public OooO0o:Lcom/ninja/engine/oOo00ooO;

.field public final OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

.field public OooO0oO:I

.field public OooO0oo:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oOo00ooO$OooO00o;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    .line 9
    .line 10
    const/high16 v0, -0x80000000

    .line 11
    .line 12
    iput v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0oo:I

    .line 13
    .line 14
    iput-object p1, p0, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/oO00oOO0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO00o(Lcom/ninja/engine/oOo00ooO;I)Z
    .locals 2

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/ninja/engine/oOo00ooO;->OooO0O0(Lcom/ninja/engine/oOo00ooO;IIZ)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public OooO0O0(Lcom/ninja/engine/oOo00ooO;IIZ)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/oOo00ooO;->OooOo()V

    .line 5
    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    if-nez p4, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOo00ooO;->OooOo0O(Lcom/ninja/engine/oOo00ooO;)Z

    .line 11
    .line 12
    .line 13
    move-result p4

    .line 14
    if-nez p4, :cond_1

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    return p1

    .line 18
    :cond_1
    iput-object p1, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 19
    .line 20
    iget-object p4, p1, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 21
    .line 22
    if-nez p4, :cond_2

    .line 23
    .line 24
    new-instance p4, Ljava/util/HashSet;

    .line 25
    .line 26
    invoke-direct {p4}, Ljava/util/HashSet;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p4, p1, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 30
    .line 31
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 32
    .line 33
    iget-object p1, p1, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 34
    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    invoke-virtual {p1, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    :cond_3
    iput p2, p0, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    .line 41
    .line 42
    iput p3, p0, Lcom/ninja/engine/oOo00ooO;->OooO0oo:I

    .line 43
    .line 44
    return v0
.end method

.method public OooO0OO(Lcom/ninja/engine/oOo00ooO;Ljava/util/HashMap;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00ooO;",
            "Ljava/util/HashMap<",
            "Lcom/ninja/engine/oO00oOO0;",
            "Lcom/ninja/engine/oO00oOO0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p1, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00ooO;->OooOO0o()Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p1, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 21
    .line 22
    iget-object v1, v1, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 23
    .line 24
    invoke-virtual {p2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Lcom/ninja/engine/oO00oOO0;

    .line 29
    .line 30
    invoke-virtual {p2, v0}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    :goto_0
    iput-object p2, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 p2, 0x0

    .line 38
    goto :goto_0

    .line 39
    :goto_1
    iget-object p2, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 40
    .line 41
    if-eqz p2, :cond_3

    .line 42
    .line 43
    iget-object v0, p2, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 44
    .line 45
    if-nez v0, :cond_2

    .line 46
    .line 47
    new-instance v0, Ljava/util/HashSet;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v0, p2, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 53
    .line 54
    :cond_2
    iget-object p2, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 55
    .line 56
    iget-object p2, p2, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 57
    .line 58
    invoke-virtual {p2, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    :cond_3
    iget p2, p1, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    .line 62
    .line 63
    iput p2, p0, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    .line 64
    .line 65
    iget p1, p1, Lcom/ninja/engine/oOo00ooO;->OooO0oo:I

    .line 66
    .line 67
    iput p1, p0, Lcom/ninja/engine/oOo00ooO;->OooO0oo:I

    .line 68
    .line 69
    return-void
.end method

.method public OooO0Oo(ILjava/util/ArrayList;Lcom/ninja/engine/DI;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/DI;",
            ">;",
            "Lcom/ninja/engine/DI;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/ninja/engine/oOo00ooO;

    .line 20
    .line 21
    iget-object v1, v1, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 22
    .line 23
    invoke-static {v1, p1, p2, p3}, Lcom/ninja/engine/oo0ooOOo;->OooO00o(Lcom/ninja/engine/oO00oOO0;ILjava/util/ArrayList;Lcom/ninja/engine/DI;)Lcom/ninja/engine/DI;

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public OooO0o()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0OO:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0O0:I

    .line 8
    .line 9
    return v0
.end method

.method public OooO0o0()Ljava/util/HashSet;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashSet<",
            "Lcom/ninja/engine/oOo00ooO;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x8

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0oo:I

    .line 14
    .line 15
    const/high16 v2, -0x80000000

    .line 16
    .line 17
    if-eq v0, v2, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-ne v0, v1, :cond_1

    .line 30
    .line 31
    iget v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0oo:I

    .line 32
    .line 33
    return v0

    .line 34
    :cond_1
    iget v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    .line 35
    .line 36
    return v0
.end method

.method public final OooO0oo()Lcom/ninja/engine/oOo00ooO;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    new-instance v0, Ljava/lang/AssertionError;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    throw v0

    .line 22
    :pswitch_0
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 23
    .line 24
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 25
    .line 26
    return-object v0

    .line 27
    :pswitch_1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 28
    .line 29
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 30
    .line 31
    return-object v0

    .line 32
    :pswitch_2
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 33
    .line 34
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 35
    .line 36
    return-object v0

    .line 37
    :pswitch_3
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 38
    .line 39
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 40
    .line 41
    return-object v0

    .line 42
    :pswitch_4
    const/4 v0, 0x0

    .line 43
    return-object v0

    .line 44
    nop

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch
.end method

.method public OooOO0()Lcom/ninja/engine/bu;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0O()Lcom/ninja/engine/oOo00ooO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0o()Lcom/ninja/engine/oOo00ooO$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOO()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-lez v0, :cond_1

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    :cond_1
    return v1
.end method

.method public OooOOO0()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lcom/ninja/engine/oOo00ooO;

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oo()Lcom/ninja/engine/oOo00ooO;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooOOOo()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    return v0

    .line 35
    :cond_2
    return v1
.end method

.method public OooOOOO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0OO:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOOOo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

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

.method public OooOOo(Lcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/oOo00ooO;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOo00ooO;->OooOOo0(Lcom/ninja/engine/oO00oOO0;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public OooOOo0(Lcom/ninja/engine/oO00oOO0;)Z
    .locals 3

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oOo00ooO;->OooOOoo(Lcom/ninja/engine/oO00oOO0;Ljava/util/HashSet;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/oOo00ooO;->OooO()Lcom/ninja/engine/oO00oOO0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/4 v2, 0x1

    .line 23
    if-ne v0, p1, :cond_1

    .line 24
    .line 25
    return v2

    .line 26
    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-ne p1, v0, :cond_2

    .line 31
    .line 32
    return v2

    .line 33
    :cond_2
    return v1
.end method

.method public final OooOOoo(Lcom/ninja/engine/oO00oOO0;Ljava/util/HashSet;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO00oOO0;",
            "Ljava/util/HashSet<",
            "Lcom/ninja/engine/oO00oOO0;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/ninja/engine/oOo00ooO;->OooO()Lcom/ninja/engine/oO00oOO0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v2, 0x1

    .line 17
    if-ne p1, v0, :cond_1

    .line 18
    .line 19
    return v2

    .line 20
    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOOoo()Ljava/util/ArrayList;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v3, 0x0

    .line 29
    :goto_0
    if-ge v3, v0, :cond_3

    .line 30
    .line 31
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Lcom/ninja/engine/oOo00ooO;

    .line 36
    .line 37
    invoke-virtual {v4, p0}, Lcom/ninja/engine/oOo00ooO;->OooOo0(Lcom/ninja/engine/oOo00ooO;)Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_2

    .line 42
    .line 43
    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooOOOo()Z

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-eqz v5, :cond_2

    .line 48
    .line 49
    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooOO0O()Lcom/ninja/engine/oOo00ooO;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO()Lcom/ninja/engine/oO00oOO0;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {p0, v4, p2}, Lcom/ninja/engine/oOo00ooO;->OooOOoo(Lcom/ninja/engine/oO00oOO0;Ljava/util/HashSet;)Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_2

    .line 62
    .line 63
    return v2

    .line 64
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    return v1
.end method

.method public OooOo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 14
    .line 15
    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 24
    .line 25
    iput-object v1, v0, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 26
    .line 27
    :cond_0
    iput-object v1, p0, Lcom/ninja/engine/oOo00ooO;->OooO00o:Ljava/util/HashSet;

    .line 28
    .line 29
    iput-object v1, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    .line 33
    .line 34
    const/high16 v1, -0x80000000

    .line 35
    .line 36
    iput v1, p0, Lcom/ninja/engine/oOo00ooO;->OooO0oo:I

    .line 37
    .line 38
    iput-boolean v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0OO:Z

    .line 39
    .line 40
    iput v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0O0:I

    .line 41
    .line 42
    return-void
.end method

.method public OooOo0(Lcom/ninja/engine/oOo00ooO;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00ooO;->OooOO0o()Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x0

    .line 16
    packed-switch v0, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    new-instance p1, Ljava/lang/AssertionError;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    throw p1

    .line 31
    :pswitch_0
    sget-object v0, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 32
    .line 33
    if-eq p1, v0, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v1, 0x0

    .line 37
    :goto_0
    return v1

    .line 38
    :pswitch_1
    sget-object v0, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 39
    .line 40
    if-eq p1, v0, :cond_3

    .line 41
    .line 42
    sget-object v0, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0o:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 43
    .line 44
    if-eq p1, v0, :cond_3

    .line 45
    .line 46
    sget-object v0, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOoOO:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 47
    .line 48
    if-eq p1, v0, :cond_3

    .line 49
    .line 50
    sget-object v0, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 51
    .line 52
    if-ne p1, v0, :cond_2

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    const/4 v1, 0x0

    .line 56
    :cond_3
    :goto_1
    return v1

    .line 57
    :pswitch_2
    sget-object v0, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo00:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 58
    .line 59
    if-eq p1, v0, :cond_5

    .line 60
    .line 61
    sget-object v0, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0O:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 62
    .line 63
    if-eq p1, v0, :cond_5

    .line 64
    .line 65
    sget-object v0, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOoO:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 66
    .line 67
    if-ne p1, v0, :cond_4

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_4
    const/4 v1, 0x0

    .line 71
    :cond_5
    :goto_2
    return v1

    .line 72
    :pswitch_3
    return v2

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public OooOo00()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    new-instance v0, Ljava/lang/AssertionError;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    throw v0

    .line 22
    :pswitch_0
    const/4 v0, 0x1

    .line 23
    return v0

    .line 24
    :pswitch_1
    const/4 v0, 0x0

    .line 25
    return v0

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public OooOo0O(Lcom/ninja/engine/oOo00ooO;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00ooO;->OooOO0o()Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne v1, v2, :cond_3

    .line 13
    .line 14
    sget-object v1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 15
    .line 16
    if-ne v2, v1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00ooO;->OooO()Lcom/ninja/engine/oO00oOO0;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->o00ooo()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/ninja/engine/oOo00ooO;->OooO()Lcom/ninja/engine/oO00oOO0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->o00ooo()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_2

    .line 37
    .line 38
    :cond_1
    return v0

    .line 39
    :cond_2
    return v3

    .line 40
    :cond_3
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    packed-switch v2, :pswitch_data_0

    .line 45
    .line 46
    .line 47
    new-instance p1, Ljava/lang/AssertionError;

    .line 48
    .line 49
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    throw p1

    .line 59
    :pswitch_0
    sget-object p1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 60
    .line 61
    if-eq v1, p1, :cond_4

    .line 62
    .line 63
    sget-object p1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOoO:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 64
    .line 65
    if-eq v1, p1, :cond_4

    .line 66
    .line 67
    sget-object p1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOoOO:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 68
    .line 69
    if-eq v1, p1, :cond_4

    .line 70
    .line 71
    const/4 v0, 0x1

    .line 72
    :cond_4
    return v0

    .line 73
    :pswitch_1
    sget-object p1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo00:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 74
    .line 75
    if-eq v1, p1, :cond_6

    .line 76
    .line 77
    sget-object p1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0O:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 78
    .line 79
    if-ne v1, p1, :cond_5

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_5
    return v3

    .line 83
    :cond_6
    :goto_0
    return v0

    .line 84
    :pswitch_2
    sget-object v2, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 85
    .line 86
    if-eq v1, v2, :cond_8

    .line 87
    .line 88
    sget-object v2, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0o:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 89
    .line 90
    if-ne v1, v2, :cond_7

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_7
    const/4 v2, 0x0

    .line 94
    goto :goto_2

    .line 95
    :cond_8
    :goto_1
    const/4 v2, 0x1

    .line 96
    :goto_2
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00ooO;->OooO()Lcom/ninja/engine/oO00oOO0;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    instance-of p1, p1, Lcom/ninja/engine/oo0oooOO;

    .line 101
    .line 102
    if-eqz p1, :cond_b

    .line 103
    .line 104
    if-nez v2, :cond_9

    .line 105
    .line 106
    sget-object p1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOoOO:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 107
    .line 108
    if-ne v1, p1, :cond_a

    .line 109
    .line 110
    :cond_9
    const/4 v0, 0x1

    .line 111
    :cond_a
    move v2, v0

    .line 112
    :cond_b
    return v2

    .line 113
    :pswitch_3
    sget-object v2, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo00:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 114
    .line 115
    if-eq v1, v2, :cond_d

    .line 116
    .line 117
    sget-object v2, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0O:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 118
    .line 119
    if-ne v1, v2, :cond_c

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_c
    const/4 v2, 0x0

    .line 123
    goto :goto_4

    .line 124
    :cond_d
    :goto_3
    const/4 v2, 0x1

    .line 125
    :goto_4
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00ooO;->OooO()Lcom/ninja/engine/oO00oOO0;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    instance-of p1, p1, Lcom/ninja/engine/oo0oooOO;

    .line 130
    .line 131
    if-eqz p1, :cond_10

    .line 132
    .line 133
    if-nez v2, :cond_e

    .line 134
    .line 135
    sget-object p1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOoO:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 136
    .line 137
    if-ne v1, p1, :cond_f

    .line 138
    .line 139
    :cond_e
    const/4 v0, 0x1

    .line 140
    :cond_f
    move v2, v0

    .line 141
    :cond_10
    return v2

    .line 142
    :pswitch_4
    return v0

    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_4
        :pswitch_4
    .end packed-switch
.end method

.method public OooOo0o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    new-instance v0, Ljava/lang/AssertionError;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    throw v0

    .line 22
    :pswitch_0
    const/4 v0, 0x0

    .line 23
    return v0

    .line 24
    :pswitch_1
    const/4 v0, 0x1

    .line 25
    return v0

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public OooOoO(Lcom/ninja/engine/o0o0000;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Lcom/ninja/engine/bu;

    .line 6
    .line 7
    sget-object v0, Lcom/ninja/engine/bu$OooO00o;->OooOOoo:Lcom/ninja/engine/bu$OooO00o;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {p1, v0, v1}, Lcom/ninja/engine/bu;-><init>(Lcom/ninja/engine/bu$OooO00o;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/ninja/engine/oOo00ooO;->OooO:Lcom/ninja/engine/bu;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/bu;->OooOO0o()V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method

.method public OooOoO0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0OO:Z

    .line 3
    .line 4
    iput v0, p0, Lcom/ninja/engine/oOo00ooO;->OooO0O0:I

    .line 5
    .line 6
    return-void
.end method

.method public OooOoOO(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oOo00ooO;->OooO0O0:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/ninja/engine/oOo00ooO;->OooO0OO:Z

    .line 5
    .line 6
    return-void
.end method

.method public OooOoo(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOo00ooO;->OooOOOo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/oOo00ooO;->OooO0oO:I

    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public OooOoo0(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOo00ooO;->OooOOOo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/oOo00ooO;->OooO0oo:I

    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, ":"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method
