.class public Lcom/ninja/engine/dv;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/dv$OooO0Oo;,
        Lcom/ninja/engine/dv$OooO0OO;,
        Lcom/ninja/engine/dv$OooO0o0;,
        Lcom/ninja/engine/dv$OooO00o;,
        Lcom/ninja/engine/dv$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooOO0O:I = -0x1

.field public static final OooOO0o:I = 0x0

.field public static final OooOOO:I = 0x2

.field public static final OooOOO0:I = 0x1

.field public static final OooOOOO:Ljava/lang/Integer;


# instance fields
.field public OooO:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/oO00oOO0;",
            ">;"
        }
    .end annotation
.end field

.field public OooO00o:Lcom/ninja/engine/oO0Oo0o0;

.field public OooO0O0:Z

.field public OooO0OO:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/il;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0Oo:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/ooO0OO0o;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0o:Lcom/ninja/engine/oO0OooOo;

.field public OooO0o0:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public OooO0oO:I

.field public OooO0oo:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public OooOO0:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    sput-object v0, Lcom/ninja/engine/dv;->OooOOOO:Ljava/lang/Integer;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/dv;->OooO0O0:Z

    .line 6
    .line 7
    new-instance v1, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    .line 13
    .line 14
    new-instance v1, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lcom/ninja/engine/dv;->OooO0Oo:Ljava/util/HashMap;

    .line 20
    .line 21
    new-instance v1, Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lcom/ninja/engine/dv;->OooO0o0:Ljava/util/HashMap;

    .line 27
    .line 28
    new-instance v1, Lcom/ninja/engine/oO0OooOo;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lcom/ninja/engine/oO0OooOo;-><init>(Lcom/ninja/engine/dv;)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/ninja/engine/dv;->OooO0o:Lcom/ninja/engine/oO0OooOo;

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    iput v2, p0, Lcom/ninja/engine/dv;->OooO0oO:I

    .line 37
    .line 38
    new-instance v2, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v2, p0, Lcom/ninja/engine/dv;->OooO0oo:Ljava/util/ArrayList;

    .line 44
    .line 45
    new-instance v2, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object v2, p0, Lcom/ninja/engine/dv;->OooO:Ljava/util/ArrayList;

    .line 51
    .line 52
    iput-boolean v0, p0, Lcom/ninja/engine/dv;->OooOO0:Z

    .line 53
    .line 54
    sget-object v0, Lcom/ninja/engine/dv;->OooOOOO:Ljava/lang/Integer;

    .line 55
    .line 56
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OooOo;->OooO0O0(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object v2, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    .line 60
    .line 61
    invoke-virtual {v2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public final OooO()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "__HELPER_KEY_"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/ninja/engine/dv;->OooO0oO:I

    .line 12
    .line 13
    add-int/lit8 v2, v1, 0x1

    .line 14
    .line 15
    iput v2, p0, Lcom/ninja/engine/dv;->OooO0oO:I

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, "__"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public OooO00o(Lcom/ninja/engine/oO00oOO;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/BI;->o000ooo()V

    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0o:Lcom/ninja/engine/oO0OooOo;

    invoke-virtual {v0}, Lcom/ninja/engine/oO0OooOo;->OoooOo0()Lcom/ninja/engine/oOO0oO0;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, p0, p1, v1}, Lcom/ninja/engine/oOO0oO0;->OooO00o(Lcom/ninja/engine/dv;Lcom/ninja/engine/oO00oOO0;I)V

    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0o:Lcom/ninja/engine/oO0OooOo;

    invoke-virtual {v0}, Lcom/ninja/engine/oO0OooOo;->Oooo00O()Lcom/ninja/engine/oOO0oO0;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, p0, p1, v1}, Lcom/ninja/engine/oOO0oO0;->OooO00o(Lcom/ninja/engine/dv;Lcom/ninja/engine/oO00oOO0;I)V

    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0Oo:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, Lcom/ninja/engine/dv;->OooO0Oo:Ljava/util/HashMap;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/ooO0OO0o;

    invoke-virtual {v2}, Lcom/ninja/engine/ooO0OO0o;->o0000oo()Lcom/ninja/engine/ooO0OOO0;

    move-result-object v2

    if-eqz v2, :cond_0

    iget-object v3, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/il;

    if-nez v3, :cond_1

    invoke-virtual {p0, v1}, Lcom/ninja/engine/dv;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    move-result-object v3

    :cond_1
    invoke-interface {v3, v2}, Lcom/ninja/engine/il;->OooO0Oo(Lcom/ninja/engine/oO00oOO0;)V

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/il;

    iget-object v3, p0, Lcom/ninja/engine/dv;->OooO0o:Lcom/ninja/engine/oO0OooOo;

    if-eq v2, v3, :cond_3

    invoke-interface {v2}, Lcom/ninja/engine/il;->OooO0OO()Lcom/ninja/engine/oOoo000;

    move-result-object v3

    instance-of v3, v3, Lcom/ninja/engine/ooO0OO0o;

    if-eqz v3, :cond_3

    invoke-interface {v2}, Lcom/ninja/engine/il;->OooO0OO()Lcom/ninja/engine/oOoo000;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/ooO0OO0o;

    invoke-virtual {v2}, Lcom/ninja/engine/ooO0OO0o;->o0000oo()Lcom/ninja/engine/ooO0OOO0;

    move-result-object v2

    if-eqz v2, :cond_3

    iget-object v3, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/il;

    if-nez v3, :cond_4

    invoke-virtual {p0, v1}, Lcom/ninja/engine/dv;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    move-result-object v3

    :cond_4
    invoke-interface {v3, v2}, Lcom/ninja/engine/il;->OooO0Oo(Lcom/ninja/engine/oO00oOO0;)V

    goto :goto_1

    :cond_5
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/il;

    iget-object v2, p0, Lcom/ninja/engine/dv;->OooO0o:Lcom/ninja/engine/oO0OooOo;

    if-eq v1, v2, :cond_7

    invoke-interface {v1}, Lcom/ninja/engine/il;->OooO00o()Lcom/ninja/engine/oO00oOO0;

    move-result-object v2

    invoke-interface {v1}, Lcom/ninja/engine/il;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/ninja/engine/oO00oOO0;->o0000oOo(Ljava/lang/String;)V

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Lcom/ninja/engine/oO00oOO0;->o000o000(Lcom/ninja/engine/oO00oOO0;)V

    invoke-interface {v1}, Lcom/ninja/engine/il;->OooO0OO()Lcom/ninja/engine/oOoo000;

    move-result-object v3

    instance-of v3, v3, Lcom/ninja/engine/oo0oooo0;

    if-eqz v3, :cond_6

    invoke-interface {v1}, Lcom/ninja/engine/il;->apply()V

    :cond_6
    invoke-virtual {p1, v2}, Lcom/ninja/engine/BI;->OooO0OO(Lcom/ninja/engine/oO00oOO0;)V

    goto :goto_2

    :cond_7
    invoke-interface {v1, p1}, Lcom/ninja/engine/il;->OooO0Oo(Lcom/ninja/engine/oO00oOO0;)V

    goto :goto_2

    :cond_8
    iget-object p1, p0, Lcom/ninja/engine/dv;->OooO0Oo:Ljava/util/HashMap;

    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lcom/ninja/engine/dv;->OooO0Oo:Ljava/util/HashMap;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/ooO0OO0o;

    invoke-virtual {v0}, Lcom/ninja/engine/ooO0OO0o;->o0000oo()Lcom/ninja/engine/ooO0OOO0;

    move-result-object v1

    if-eqz v1, :cond_9

    iget-object v1, v0, Lcom/ninja/engine/ooO0OO0o;->o00Ooo:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    iget-object v3, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/il;

    invoke-virtual {v0}, Lcom/ninja/engine/ooO0OO0o;->o0000oo()Lcom/ninja/engine/ooO0OOO0;

    move-result-object v3

    invoke-interface {v2}, Lcom/ninja/engine/il;->OooO00o()Lcom/ninja/engine/oO00oOO0;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/ninja/engine/ooO0OOO0;->OooO0OO(Lcom/ninja/engine/oO00oOO0;)V

    goto :goto_4

    :cond_9
    invoke-virtual {v0}, Lcom/ninja/engine/ooO0OO0o;->apply()V

    goto :goto_3

    :cond_a
    iget-object p1, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_b
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/il;

    iget-object v1, p0, Lcom/ninja/engine/dv;->OooO0o:Lcom/ninja/engine/oO0OooOo;

    if-eq v0, v1, :cond_b

    invoke-interface {v0}, Lcom/ninja/engine/il;->OooO0OO()Lcom/ninja/engine/oOoo000;

    move-result-object v1

    instance-of v1, v1, Lcom/ninja/engine/ooO0OO0o;

    if-eqz v1, :cond_b

    invoke-interface {v0}, Lcom/ninja/engine/il;->OooO0OO()Lcom/ninja/engine/oOoo000;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/ooO0OO0o;

    invoke-virtual {v1}, Lcom/ninja/engine/ooO0OO0o;->o0000oo()Lcom/ninja/engine/ooO0OOO0;

    move-result-object v2

    if-eqz v2, :cond_b

    iget-object v1, v1, Lcom/ninja/engine/ooO0OO0o;->o00Ooo:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    iget-object v4, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ninja/engine/il;

    if-eqz v4, :cond_c

    invoke-interface {v4}, Lcom/ninja/engine/il;->OooO00o()Lcom/ninja/engine/oO00oOO0;

    move-result-object v3

    :goto_7
    invoke-virtual {v2, v3}, Lcom/ninja/engine/ooO0OOO0;->OooO0OO(Lcom/ninja/engine/oO00oOO0;)V

    goto :goto_6

    :cond_c
    instance-of v4, v3, Lcom/ninja/engine/il;

    if-eqz v4, :cond_d

    check-cast v3, Lcom/ninja/engine/il;

    invoke-interface {v3}, Lcom/ninja/engine/il;->OooO00o()Lcom/ninja/engine/oO00oOO0;

    move-result-object v3

    goto :goto_7

    :cond_d
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "couldn\'t find reference for "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_6

    :cond_e
    invoke-interface {v0}, Lcom/ninja/engine/il;->apply()V

    goto :goto_5

    :cond_f
    iget-object p1, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_10
    :goto_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_11

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/il;

    invoke-interface {v1}, Lcom/ninja/engine/il;->apply()V

    invoke-interface {v1}, Lcom/ninja/engine/il;->OooO00o()Lcom/ninja/engine/oO00oOO0;

    move-result-object v1

    if-eqz v1, :cond_10

    if-eqz v0, :cond_10

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v1, Lcom/ninja/engine/oO00oOO0;->OooOOOO:Ljava/lang/String;

    goto :goto_8

    :cond_11
    return-void
.end method

.method public OooO0O0(Ljava/lang/Object;Lcom/ninja/engine/dv$OooO0OO;)Lcom/ninja/engine/o0O0oo;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/dv;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/ninja/engine/oO0OooOo;->OooO0OO()Lcom/ninja/engine/oOoo000;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/oO0OooOo;->OooO0OO()Lcom/ninja/engine/oOoo000;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    instance-of v0, v0, Lcom/ninja/engine/o0O0oo;

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0O0oo;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0O0oo;-><init>(Lcom/ninja/engine/dv;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p2}, Lcom/ninja/engine/o0O0oo;->o0000O0O(Lcom/ninja/engine/dv$OooO0OO;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oO0OooOo;->o00oO0o(Lcom/ninja/engine/oOoo000;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/oO0OooOo;->OooO0OO()Lcom/ninja/engine/oOoo000;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Lcom/ninja/engine/o0O0oo;

    .line 35
    .line 36
    return-object p1
.end method

.method public OooO0OO(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0oo:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/ninja/engine/dv;->OooOO0:Z

    .line 8
    .line 9
    return-void
.end method

.method public varargs OooO0Oo([Ljava/lang/Object;)Lcom/ninja/engine/o000oo0o;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lcom/ninja/engine/dv$OooO0Oo;->OooOo0:Lcom/ninja/engine/dv$OooO0Oo;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/dv;->OooOo0(Ljava/lang/Object;Lcom/ninja/engine/dv$OooO0Oo;)Lcom/ninja/engine/ooO0OO0o;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/ninja/engine/o000oo0o;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/ninja/engine/ooO0OO0o;->o0000([Ljava/lang/Object;)Lcom/ninja/engine/ooO0OO0o;

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/ninja/engine/il;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/ninja/engine/dv;->OooO0oo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    invoke-interface {v0, p1}, Lcom/ninja/engine/il;->OooO0O0(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    instance-of p1, v0, Lcom/ninja/engine/oO0OooOo;

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    check-cast v0, Lcom/ninja/engine/oO0OooOo;

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    return-object p1
.end method

.method public varargs OooO0o0([Ljava/lang/Object;)Lcom/ninja/engine/o000oo;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lcom/ninja/engine/dv$OooO0Oo;->OooOo0O:Lcom/ninja/engine/dv$OooO0Oo;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/dv;->OooOo0(Ljava/lang/Object;Lcom/ninja/engine/dv$OooO0Oo;)Lcom/ninja/engine/ooO0OO0o;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/ninja/engine/o000oo;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/ninja/engine/ooO0OO0o;->o0000([Ljava/lang/Object;)Lcom/ninja/engine/ooO0OO0o;

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public OooO0oO(Ljava/lang/Object;)I
    .locals 1

    .line 1
    instance-of v0, p1, Ljava/lang/Float;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    instance-of v0, p1, Ljava/lang/Integer;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    check-cast p1, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method public OooO0oo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;
    .locals 0

    .line 1
    new-instance p1, Lcom/ninja/engine/oO0OooOo;

    .line 2
    .line 3
    invoke-direct {p1, p0}, Lcom/ninja/engine/oO0OooOo;-><init>(Lcom/ninja/engine/dv;)V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method

.method public OooOO0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p0, v1}, Lcom/ninja/engine/dv;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    instance-of v3, v2, Lcom/ninja/engine/oO0OooOo;

    .line 26
    .line 27
    if-nez v3, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {v2, v1}, Lcom/ninja/engine/oO0OooOo;->o0OO00O(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-void
.end method

.method public OooOO0O()Lcom/ninja/engine/oO0Oo0o0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO00o:Lcom/ninja/engine/oO0Oo0o0;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0o(Ljava/lang/Object;Z)Lcom/ninja/engine/oo00OOo;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/dv;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/ninja/engine/oO0OooOo;->OooO0OO()Lcom/ninja/engine/oOoo000;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/oO0OooOo;->OooO0OO()Lcom/ninja/engine/oOoo000;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    instance-of v0, v0, Lcom/ninja/engine/oo00OOo;

    .line 16
    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    :cond_0
    if-eqz p2, :cond_1

    .line 20
    .line 21
    new-instance p2, Lcom/ninja/engine/oo00OOo;

    .line 22
    .line 23
    sget-object v0, Lcom/ninja/engine/dv$OooO0Oo;->OooOoO:Lcom/ninja/engine/dv$OooO0Oo;

    .line 24
    .line 25
    invoke-direct {p2, p0, v0}, Lcom/ninja/engine/oo00OOo;-><init>(Lcom/ninja/engine/dv;Lcom/ninja/engine/dv$OooO0Oo;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    new-instance p2, Lcom/ninja/engine/oo00OOo;

    .line 30
    .line 31
    sget-object v0, Lcom/ninja/engine/dv$OooO0Oo;->OooOoO0:Lcom/ninja/engine/dv$OooO0Oo;

    .line 32
    .line 33
    invoke-direct {p2, p0, v0}, Lcom/ninja/engine/oo00OOo;-><init>(Lcom/ninja/engine/dv;Lcom/ninja/engine/dv$OooO0Oo;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO0OooOo;->o00oO0o(Lcom/ninja/engine/oOoo000;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    invoke-virtual {p1}, Lcom/ninja/engine/oO0OooOo;->OooO0OO()Lcom/ninja/engine/oOoo000;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Lcom/ninja/engine/oo00OOo;

    .line 44
    .line 45
    return-object p1
.end method

.method public OooOOO()Lcom/ninja/engine/oo00OOo;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lcom/ninja/engine/dv$OooO0Oo;->OooOoO0:Lcom/ninja/engine/dv$OooO0Oo;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/dv;->OooOo0(Ljava/lang/Object;Lcom/ninja/engine/dv$OooO0Oo;)Lcom/ninja/engine/ooO0OO0o;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/ninja/engine/oo00OOo;

    .line 9
    .line 10
    return-object v0
.end method

.method public OooOOO0(Ljava/lang/Object;Ljava/lang/String;)Lcom/ninja/engine/ooo0O0oo;
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/dv;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/ninja/engine/oO0OooOo;->OooO0OO()Lcom/ninja/engine/oOoo000;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/oO0OooOo;->OooO0OO()Lcom/ninja/engine/oOoo000;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    instance-of v0, v0, Lcom/ninja/engine/ooo0O0oo;

    .line 16
    .line 17
    if-nez v0, :cond_3

    .line 18
    .line 19
    :cond_0
    sget-object v0, Lcom/ninja/engine/dv$OooO0Oo;->OooOoOO:Lcom/ninja/engine/dv$OooO0Oo;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p2, v1}, Ljava/lang/String;->charAt(I)C

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/16 v3, 0x72

    .line 27
    .line 28
    if-ne v2, v3, :cond_1

    .line 29
    .line 30
    sget-object v0, Lcom/ninja/engine/dv$OooO0Oo;->OooOoo0:Lcom/ninja/engine/dv$OooO0Oo;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {p2, v1}, Ljava/lang/String;->charAt(I)C

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    const/16 v1, 0x63

    .line 38
    .line 39
    if-ne p2, v1, :cond_2

    .line 40
    .line 41
    sget-object v0, Lcom/ninja/engine/dv$OooO0Oo;->OooOoo:Lcom/ninja/engine/dv$OooO0Oo;

    .line 42
    .line 43
    :cond_2
    :goto_0
    new-instance p2, Lcom/ninja/engine/ooo0O0oo;

    .line 44
    .line 45
    invoke-direct {p2, p0, v0}, Lcom/ninja/engine/ooo0O0oo;-><init>(Lcom/ninja/engine/dv;Lcom/ninja/engine/dv$OooO0Oo;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO0OooOo;->o00oO0o(Lcom/ninja/engine/oOoo000;)V

    .line 49
    .line 50
    .line 51
    :cond_3
    invoke-virtual {p1}, Lcom/ninja/engine/oO0OooOo;->OooO0OO()Lcom/ninja/engine/oOoo000;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Lcom/ninja/engine/ooo0O0oo;

    .line 56
    .line 57
    return-object p1
.end method

.method public varargs OooOOOO([Ljava/lang/Object;)Lcom/ninja/engine/oo00OOo;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lcom/ninja/engine/dv$OooO0Oo;->OooOoO0:Lcom/ninja/engine/dv$OooO0Oo;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/dv;->OooOo0(Ljava/lang/Object;Lcom/ninja/engine/dv$OooO0Oo;)Lcom/ninja/engine/ooO0OO0o;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/ninja/engine/oo00OOo;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/ninja/engine/ooO0OO0o;->o0000([Ljava/lang/Object;)Lcom/ninja/engine/ooO0OO0o;

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public OooOOOo(Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0o0:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0o0:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/util/ArrayList;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return-object p1
.end method

.method public varargs OooOOo([Ljava/lang/Object;)Lcom/ninja/engine/oo00OOo;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lcom/ninja/engine/dv$OooO0Oo;->OooOoO:Lcom/ninja/engine/dv$OooO0Oo;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/dv;->OooOo0(Ljava/lang/Object;Lcom/ninja/engine/dv$OooO0Oo;)Lcom/ninja/engine/ooO0OO0o;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/ninja/engine/oo00OOo;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/ninja/engine/ooO0OO0o;->o0000([Ljava/lang/Object;)Lcom/ninja/engine/ooO0OO0o;

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public OooOOo0()Lcom/ninja/engine/oo00OOo;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lcom/ninja/engine/dv$OooO0Oo;->OooOoO:Lcom/ninja/engine/dv$OooO0Oo;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/dv;->OooOo0(Ljava/lang/Object;Lcom/ninja/engine/dv$OooO0Oo;)Lcom/ninja/engine/ooO0OO0o;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/ninja/engine/oo00OOo;

    .line 9
    .line 10
    return-object v0
.end method

.method public OooOOoo(Ljava/lang/Object;I)Lcom/ninja/engine/oo0oooo0;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/dv;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oO0OooOo;->OooO0OO()Lcom/ninja/engine/oOoo000;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/oO0OooOo;->OooO0OO()Lcom/ninja/engine/oOoo000;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    instance-of v1, v1, Lcom/ninja/engine/oo0oooo0;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    :cond_0
    new-instance v1, Lcom/ninja/engine/oo0oooo0;

    .line 20
    .line 21
    invoke-direct {v1, p0}, Lcom/ninja/engine/oo0oooo0;-><init>(Lcom/ninja/engine/dv;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, p2}, Lcom/ninja/engine/oo0oooo0;->OooO0oo(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p1}, Lcom/ninja/engine/oo0oooo0;->OooO0O0(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO0OooOo;->o00oO0o(Lcom/ninja/engine/oOoo000;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-virtual {v0}, Lcom/ninja/engine/oO0OooOo;->OooO0OO()Lcom/ninja/engine/oOoo000;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Lcom/ninja/engine/oo0oooo0;

    .line 38
    .line 39
    return-object p1
.end method

.method public OooOo(Ljava/lang/Object;)Lcom/ninja/engine/oo0oooo0;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/dv;->OooOOoo(Ljava/lang/Object;I)Lcom/ninja/engine/oo0oooo0;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public OooOo0(Ljava/lang/Object;Lcom/ninja/engine/dv$OooO0Oo;)Lcom/ninja/engine/ooO0OO0o;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/dv;->OooO()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0Oo:Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/ninja/engine/ooO0OO0o;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    packed-switch v0, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    :pswitch_0
    new-instance v0, Lcom/ninja/engine/ooO0OO0o;

    .line 25
    .line 26
    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/ooO0OO0o;-><init>(Lcom/ninja/engine/dv;Lcom/ninja/engine/dv$OooO0Oo;)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :pswitch_1
    new-instance v0, Lcom/ninja/engine/ooo0O0oo;

    .line 31
    .line 32
    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/ooo0O0oo;-><init>(Lcom/ninja/engine/dv;Lcom/ninja/engine/dv$OooO0Oo;)V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :pswitch_2
    new-instance v0, Lcom/ninja/engine/oo00OOo;

    .line 37
    .line 38
    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/oo00OOo;-><init>(Lcom/ninja/engine/dv;Lcom/ninja/engine/dv$OooO0Oo;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :pswitch_3
    new-instance p2, Lcom/ninja/engine/o0O0oo;

    .line 43
    .line 44
    invoke-direct {p2, p0}, Lcom/ninja/engine/o0O0oo;-><init>(Lcom/ninja/engine/dv;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    move-object v0, p2

    .line 48
    goto :goto_1

    .line 49
    :pswitch_4
    new-instance p2, Lcom/ninja/engine/o000oo;

    .line 50
    .line 51
    invoke-direct {p2, p0}, Lcom/ninja/engine/o000oo;-><init>(Lcom/ninja/engine/dv;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :pswitch_5
    new-instance p2, Lcom/ninja/engine/o000oo0o;

    .line 56
    .line 57
    invoke-direct {p2, p0}, Lcom/ninja/engine/o000oo0o;-><init>(Lcom/ninja/engine/dv;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :pswitch_6
    new-instance p2, Lcom/ninja/engine/YF;

    .line 62
    .line 63
    invoke-direct {p2, p0}, Lcom/ninja/engine/YF;-><init>(Lcom/ninja/engine/dv;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :pswitch_7
    new-instance p2, Lcom/ninja/engine/ooOO00;

    .line 68
    .line 69
    invoke-direct {p2, p0}, Lcom/ninja/engine/ooOO00;-><init>(Lcom/ninja/engine/dv;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :goto_1
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO0OooOo;->OooO0O0(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object p2, p0, Lcom/ninja/engine/dv;->OooO0Oo:Ljava/util/HashMap;

    .line 77
    .line 78
    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    :cond_1
    return-object v0

    .line 82
    nop

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public OooOo00(Lcom/ninja/engine/oOO0oO0;)Lcom/ninja/engine/dv;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/dv;->Oooo00o(Lcom/ninja/engine/oOO0oO0;)Lcom/ninja/engine/dv;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOo0O()Lcom/ninja/engine/ooOO00;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lcom/ninja/engine/dv$OooO0Oo;->OooOOoo:Lcom/ninja/engine/dv$OooO0Oo;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/dv;->OooOo0(Ljava/lang/Object;Lcom/ninja/engine/dv$OooO0Oo;)Lcom/ninja/engine/ooO0OO0o;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/ninja/engine/ooOO00;

    .line 9
    .line 10
    return-object v0
.end method

.method public varargs OooOo0o([Ljava/lang/Object;)Lcom/ninja/engine/ooOO00;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lcom/ninja/engine/dv$OooO0Oo;->OooOOoo:Lcom/ninja/engine/dv$OooO0Oo;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/dv;->OooOo0(Ljava/lang/Object;Lcom/ninja/engine/dv$OooO0Oo;)Lcom/ninja/engine/ooO0OO0o;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/ninja/engine/ooOO00;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/ninja/engine/ooO0OO0o;->o0000([Ljava/lang/Object;)Lcom/ninja/engine/ooO0OO0o;

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public OooOoO()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/dv;->OooO0O0:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOoO0(Lcom/ninja/engine/oO00oOO0;)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/dv;->OooOO0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0oo:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v2, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    .line 27
    .line 28
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lcom/ninja/engine/il;

    .line 33
    .line 34
    invoke-interface {v1}, Lcom/ninja/engine/il;->OooO00o()Lcom/ninja/engine/oO00oOO0;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    iget-object v2, p0, Lcom/ninja/engine/dv;->OooO:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 v0, 0x0

    .line 47
    iput-boolean v0, p0, Lcom/ninja/engine/dv;->OooOO0:Z

    .line 48
    .line 49
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO:Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    return p1
.end method

.method public OooOoOO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/dv;->OooO0O0:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    return v0
.end method

.method public OooOoo(Ljava/lang/Object;)Lcom/ninja/engine/il;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/il;

    .line 8
    .line 9
    return-object p1
.end method

.method public OooOoo0(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/dv;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO0OooOo;->o0OO00O(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public OooOooO()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v2, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lcom/ninja/engine/il;

    .line 28
    .line 29
    invoke-interface {v1}, Lcom/ninja/engine/il;->OooO00o()Lcom/ninja/engine/oO00oOO0;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->o0000oo()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0OO:Ljava/util/HashMap;

    .line 43
    .line 44
    sget-object v1, Lcom/ninja/engine/dv;->OooOOOO:Ljava/lang/Integer;

    .line 45
    .line 46
    iget-object v2, p0, Lcom/ninja/engine/dv;->OooO0o:Lcom/ninja/engine/oO0OooOo;

    .line 47
    .line 48
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0Oo:Ljava/util/HashMap;

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0o0:Ljava/util/HashMap;

    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0oo:Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 64
    .line 65
    .line 66
    const/4 v0, 0x1

    .line 67
    iput-boolean v0, p0, Lcom/ninja/engine/dv;->OooOO0:Z

    .line 68
    .line 69
    return-void
.end method

.method public OooOooo(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0o:Lcom/ninja/engine/oO0OooOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oO0OooOo;->Oooo00O()Lcom/ninja/engine/oOO0oO0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOO0oO0;->OooOO0O(I)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public Oooo(Lcom/ninja/engine/oOO0oO0;)Lcom/ninja/engine/dv;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/dv;->Oooo0o0(Lcom/ninja/engine/oOO0oO0;)Lcom/ninja/engine/dv;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public Oooo0(Z)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/dv;->OooO0O0:Z

    .line 2
    .line 3
    return-void
.end method

.method public Oooo000(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0o:Lcom/ninja/engine/oO0OooOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oO0OooOo;->OoooOo0()Lcom/ninja/engine/oOO0oO0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOO0oO0;->OooOO0O(I)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public Oooo00O(Lcom/ninja/engine/oO0Oo0o0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/dv;->OooO00o:Lcom/ninja/engine/oO0Oo0o0;

    .line 2
    .line 3
    return-void
.end method

.method public Oooo00o(Lcom/ninja/engine/oOO0oO0;)Lcom/ninja/engine/dv;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0o:Lcom/ninja/engine/oO0OooOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO0OooOo;->o00oO0O(Lcom/ninja/engine/oOO0oO0;)Lcom/ninja/engine/oO0OooOo;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public Oooo0O0(Z)V
    .locals 0

    .line 1
    xor-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    iput-boolean p1, p0, Lcom/ninja/engine/dv;->OooO0O0:Z

    .line 4
    .line 5
    return-void
.end method

.method public Oooo0OO(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/dv;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/ninja/engine/oO0OooOo;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0, p2}, Lcom/ninja/engine/oO0OooOo;->o0ooOoO(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0o0:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    new-instance v0, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/ninja/engine/dv;->OooO0o0:Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-virtual {v1, p2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0o0:Ljava/util/HashMap;

    .line 32
    .line 33
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    move-object v0, p2

    .line 38
    check-cast v0, Ljava/util/ArrayList;

    .line 39
    .line 40
    :goto_0
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method

.method public Oooo0o()Lcom/ninja/engine/YF;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lcom/ninja/engine/dv$OooO0Oo;->OooOo00:Lcom/ninja/engine/dv$OooO0Oo;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/dv;->OooOo0(Ljava/lang/Object;Lcom/ninja/engine/dv$OooO0Oo;)Lcom/ninja/engine/ooO0OO0o;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/ninja/engine/YF;

    .line 9
    .line 10
    return-object v0
.end method

.method public Oooo0o0(Lcom/ninja/engine/oOO0oO0;)Lcom/ninja/engine/dv;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dv;->OooO0o:Lcom/ninja/engine/oO0OooOo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO0OooOo;->oo0o0Oo(Lcom/ninja/engine/oOO0oO0;)Lcom/ninja/engine/oO0OooOo;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public varargs Oooo0oO([Ljava/lang/Object;)Lcom/ninja/engine/YF;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lcom/ninja/engine/dv$OooO0Oo;->OooOo00:Lcom/ninja/engine/dv$OooO0Oo;

    .line 3
    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/dv;->OooOo0(Ljava/lang/Object;Lcom/ninja/engine/dv$OooO0Oo;)Lcom/ninja/engine/ooO0OO0o;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/ninja/engine/YF;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/ninja/engine/ooO0OO0o;->o0000([Ljava/lang/Object;)Lcom/ninja/engine/ooO0OO0o;

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public Oooo0oo(Ljava/lang/Object;)Lcom/ninja/engine/oo0oooo0;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/dv;->OooOOoo(Ljava/lang/Object;I)Lcom/ninja/engine/oo0oooo0;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method
