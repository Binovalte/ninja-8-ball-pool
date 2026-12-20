.class public Landroidx/lifecycle/OooOO0o;
.super Landroidx/lifecycle/OooO0oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/OooOO0o$OooO00o;,
        Landroidx/lifecycle/OooOO0o$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooOO0:Landroidx/lifecycle/OooOO0o$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# instance fields
.field public OooO:Ljava/util/ArrayList;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/lifecycle/OooO0oo$OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0O0:Z

.field public OooO0OO:Lcom/ninja/engine/oOoo0o0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOoo0o0<",
            "Lcom/ninja/engine/o0o0000O;",
            "Landroidx/lifecycle/OooOO0o$OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0Oo:Landroidx/lifecycle/OooO0oo$OooO0O0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public OooO0o:I

.field public final OooO0o0:Ljava/lang/ref/WeakReference;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/ninja/engine/O0O000O;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0oO:Z

.field public OooO0oo:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroidx/lifecycle/OooOO0o$OooO00o;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroidx/lifecycle/OooOO0o$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    sput-object v0, Landroidx/lifecycle/OooOO0o;->OooOO0:Landroidx/lifecycle/OooOO0o$OooO00o;

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/O0O000O;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "provider"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    invoke-direct {p0, p1, v0}, Landroidx/lifecycle/OooOO0o;-><init>(Lcom/ninja/engine/O0O000O;Z)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/O0O000O;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Landroidx/lifecycle/OooO0oo;-><init>()V

    iput-boolean p2, p0, Landroidx/lifecycle/OooOO0o;->OooO0O0:Z

    new-instance p2, Lcom/ninja/engine/oOoo0o0;

    invoke-direct {p2}, Lcom/ninja/engine/oOoo0o0;-><init>()V

    iput-object p2, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    sget-object p2, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo00:Landroidx/lifecycle/OooO0oo$OooO0O0;

    iput-object p2, p0, Landroidx/lifecycle/OooOO0o;->OooO0Oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, Landroidx/lifecycle/OooOO0o;->OooO:Ljava/util/ArrayList;

    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, Landroidx/lifecycle/OooOO0o;->OooO0o0:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/O0O000O;ZLcom/ninja/engine/oOO000oo;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, Landroidx/lifecycle/OooOO0o;-><init>(Lcom/ninja/engine/O0O000O;Z)V

    return-void
.end method

.method public static final OooO0oo(Lcom/ninja/engine/O0O000O;)Landroidx/lifecycle/OooOO0o;
    .locals 1
    .param p0    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooOO0o;->OooOO0:Landroidx/lifecycle/OooOO0o$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroidx/lifecycle/OooOO0o$OooO00o;->OooO00o(Lcom/ninja/engine/O0O000O;)Landroidx/lifecycle/OooOO0o;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final OooOOOO(Landroidx/lifecycle/OooO0oo$OooO0O0;Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO0O0;
    .locals 1
    .param p0    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooOO0o;->OooOO0:Landroidx/lifecycle/OooOO0o$OooO00o;

    invoke-virtual {v0, p0, p1}, Landroidx/lifecycle/OooOO0o$OooO00o;->OooO0O0(Landroidx/lifecycle/OooO0oo$OooO0O0;Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO0O0;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final OooO(Ljava/lang/String;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "RestrictedApi"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0O0:Z

    if-eqz v0, :cond_1

    invoke-static {}, Lcom/ninja/engine/o00oo0Oo;->OooO0oo()Lcom/ninja/engine/o00oo0Oo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/o00oo0Oo;->OooO0OO()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Method "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " must be called on the main thread"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    return-void
.end method

.method public OooO00o(Lcom/ninja/engine/o0o0000O;)V
    .locals 6
    .param p1    # Lcom/ninja/engine/o0o0000O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "observer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "addObserver"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOO0o;->OooO(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0Oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 12
    .line 13
    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOOoo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo00:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 19
    .line 20
    :goto_0
    new-instance v0, Landroidx/lifecycle/OooOO0o$OooO0O0;

    .line 21
    .line 22
    invoke-direct {v0, p1, v1}, Landroidx/lifecycle/OooOO0o$OooO0O0;-><init>(Lcom/ninja/engine/o0o0000O;Landroidx/lifecycle/OooO0oo$OooO0O0;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    .line 26
    .line 27
    invoke-virtual {v1, p1, v0}, Lcom/ninja/engine/oOoo0o0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Landroidx/lifecycle/OooOO0o$OooO0O0;

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-object v1, p0, Landroidx/lifecycle/OooOO0o;->OooO0o0:Ljava/lang/ref/WeakReference;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lcom/ninja/engine/O0O000O;

    .line 43
    .line 44
    if-nez v1, :cond_2

    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    iget v2, p0, Landroidx/lifecycle/OooOO0o;->OooO0o:I

    .line 48
    .line 49
    const/4 v3, 0x1

    .line 50
    if-nez v2, :cond_4

    .line 51
    .line 52
    iget-boolean v2, p0, Landroidx/lifecycle/OooOO0o;->OooO0oO:Z

    .line 53
    .line 54
    if-eqz v2, :cond_3

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    const/4 v2, 0x0

    .line 58
    goto :goto_2

    .line 59
    :cond_4
    :goto_1
    const/4 v2, 0x1

    .line 60
    :goto_2
    invoke-virtual {p0, p1}, Landroidx/lifecycle/OooOO0o;->OooO0oO(Lcom/ninja/engine/o0o0000O;)Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    iget v5, p0, Landroidx/lifecycle/OooOO0o;->OooO0o:I

    .line 65
    .line 66
    add-int/2addr v5, v3

    .line 67
    iput v5, p0, Landroidx/lifecycle/OooOO0o;->OooO0o:I

    .line 68
    .line 69
    :goto_3
    invoke-virtual {v0}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-virtual {v3, v4}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-gez v3, :cond_6

    .line 78
    .line 79
    iget-object v3, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    .line 80
    .line 81
    invoke-virtual {v3, p1}, Lcom/ninja/engine/oOoo0o0;->contains(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_6

    .line 86
    .line 87
    invoke-virtual {v0}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-virtual {p0, v3}, Landroidx/lifecycle/OooOO0o;->OooOOo(Landroidx/lifecycle/OooO0oo$OooO0O0;)V

    .line 92
    .line 93
    .line 94
    sget-object v3, Landroidx/lifecycle/OooO0oo$OooO00o;->Companion:Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;

    .line 95
    .line 96
    invoke-virtual {v0}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-virtual {v3, v4}, Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;->OooO0OO(Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    if-eqz v3, :cond_5

    .line 105
    .line 106
    invoke-virtual {v0, v1, v3}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO00o(Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, Landroidx/lifecycle/OooOO0o;->OooOOo0()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, p1}, Landroidx/lifecycle/OooOO0o;->OooO0oO(Lcom/ninja/engine/o0o0000O;)Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    goto :goto_3

    .line 117
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 118
    .line 119
    new-instance v1, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 122
    .line 123
    .line 124
    const-string v2, "no event up from "

    .line 125
    .line 126
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw p1

    .line 144
    :cond_6
    if-nez v2, :cond_7

    .line 145
    .line 146
    invoke-virtual {p0}, Landroidx/lifecycle/OooOO0o;->OooOo00()V

    .line 147
    .line 148
    .line 149
    :cond_7
    iget p1, p0, Landroidx/lifecycle/OooOO0o;->OooO0o:I

    .line 150
    .line 151
    add-int/lit8 p1, p1, -0x1

    .line 152
    .line 153
    iput p1, p0, Landroidx/lifecycle/OooOO0o;->OooO0o:I

    .line 154
    .line 155
    return-void
.end method

.method public OooO0O0()Landroidx/lifecycle/OooO0oo$OooO0O0;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0Oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    return-object v0
.end method

.method public OooO0Oo(Lcom/ninja/engine/o0o0000O;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0o0000O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "observer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "removeObserver"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOO0o;->OooO(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOoo0o0;->OooO0oo(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final OooO0o(Lcom/ninja/engine/O0O000O;)V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/bo;->OooO00o()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "observerMap.descendingIterator()"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    iget-boolean v1, p0, Landroidx/lifecycle/OooOO0o;->OooO0oo:Z

    .line 19
    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/util/Map$Entry;

    .line 27
    .line 28
    const-string v2, "next()"

    .line 29
    .line 30
    invoke-static {v1, v2}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Lcom/ninja/engine/o0o0000O;

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Landroidx/lifecycle/OooOO0o$OooO0O0;

    .line 44
    .line 45
    :goto_0
    invoke-virtual {v1}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    iget-object v4, p0, Landroidx/lifecycle/OooOO0o;->OooO0Oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-lez v3, :cond_0

    .line 56
    .line 57
    iget-boolean v3, p0, Landroidx/lifecycle/OooOO0o;->OooO0oo:Z

    .line 58
    .line 59
    if-nez v3, :cond_0

    .line 60
    .line 61
    iget-object v3, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    .line 62
    .line 63
    invoke-virtual {v3, v2}, Lcom/ninja/engine/oOoo0o0;->contains(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_0

    .line 68
    .line 69
    sget-object v3, Landroidx/lifecycle/OooO0oo$OooO00o;->Companion:Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;

    .line 70
    .line 71
    invoke-virtual {v1}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-virtual {v3, v4}, Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;->OooO00o(Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    if-eqz v3, :cond_1

    .line 80
    .line 81
    invoke-virtual {v3}, Landroidx/lifecycle/OooO0oo$OooO00o;->OooO0o()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-virtual {p0, v4}, Landroidx/lifecycle/OooOO0o;->OooOOo(Landroidx/lifecycle/OooO0oo$OooO0O0;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, p1, v3}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO00o(Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Landroidx/lifecycle/OooOO0o;->OooOOo0()V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 96
    .line 97
    new-instance v0, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    const-string v2, "no event down from "

    .line 103
    .line 104
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw p1

    .line 122
    :cond_2
    return-void
.end method

.method public final OooO0oO(Lcom/ninja/engine/o0o0000O;)Landroidx/lifecycle/OooO0oo$OooO0O0;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOoo0o0;->OooO(Ljava/lang/Object;)Ljava/util/Map$Entry;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Landroidx/lifecycle/OooOO0o$OooO0O0;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object p1, v0

    .line 24
    :goto_0
    iget-object v1, p0, Landroidx/lifecycle/OooOO0o;->OooO:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    xor-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    add-int/lit8 v1, v1, -0x1

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 47
    .line 48
    :cond_1
    sget-object v1, Landroidx/lifecycle/OooOO0o;->OooOO0:Landroidx/lifecycle/OooOO0o$OooO00o;

    .line 49
    .line 50
    iget-object v2, p0, Landroidx/lifecycle/OooOO0o;->OooO0Oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 51
    .line 52
    invoke-virtual {v1, v2, p1}, Landroidx/lifecycle/OooOO0o$OooO00o;->OooO0O0(Landroidx/lifecycle/OooO0oo$OooO0O0;Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {v1, p1, v0}, Landroidx/lifecycle/OooOO0o$OooO00o;->OooO0O0(Landroidx/lifecycle/OooO0oo$OooO0O0;Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    return-object p1
.end method

.method public final OooOO0(Lcom/ninja/engine/O0O000O;)V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/bo;->OooO0Oo()Lcom/ninja/engine/bo$OooO0Oo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "observerMap.iteratorWithAdditions()"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    iget-boolean v1, p0, Landroidx/lifecycle/OooOO0o;->OooO0oo:Z

    .line 19
    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/util/Map$Entry;

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lcom/ninja/engine/o0o0000O;

    .line 33
    .line 34
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Landroidx/lifecycle/OooOO0o$OooO0O0;

    .line 39
    .line 40
    :goto_0
    invoke-virtual {v1}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v4, p0, Landroidx/lifecycle/OooOO0o;->OooO0Oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 45
    .line 46
    invoke-virtual {v3, v4}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-gez v3, :cond_0

    .line 51
    .line 52
    iget-boolean v3, p0, Landroidx/lifecycle/OooOO0o;->OooO0oo:Z

    .line 53
    .line 54
    if-nez v3, :cond_0

    .line 55
    .line 56
    iget-object v3, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    .line 57
    .line 58
    invoke-virtual {v3, v2}, Lcom/ninja/engine/oOoo0o0;->contains(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_0

    .line 63
    .line 64
    invoke-virtual {v1}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {p0, v3}, Landroidx/lifecycle/OooOO0o;->OooOOo(Landroidx/lifecycle/OooO0oo$OooO0O0;)V

    .line 69
    .line 70
    .line 71
    sget-object v3, Landroidx/lifecycle/OooO0oo$OooO00o;->Companion:Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;

    .line 72
    .line 73
    invoke-virtual {v1}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v3, v4}, Landroidx/lifecycle/OooO0oo$OooO00o$OooO00o;->OooO0OO(Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    if-eqz v3, :cond_1

    .line 82
    .line 83
    invoke-virtual {v1, p1, v3}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO00o(Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Landroidx/lifecycle/OooOO0o;->OooOOo0()V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 91
    .line 92
    new-instance v0, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 95
    .line 96
    .line 97
    const-string v2, "no event up from "

    .line 98
    .line 99
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p1

    .line 117
    :cond_2
    return-void
.end method

.method public OooOO0O()I
    .locals 1

    .line 1
    const-string v0, "getObserverCount"

    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOO0o;->OooO(Ljava/lang/String;)V

    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/bo;->size()I

    move-result v0

    return v0
.end method

.method public OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/OooO0oo$OooO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "event"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "handleLifecycleEvent"

    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOO0o;->OooO(Ljava/lang/String;)V

    invoke-virtual {p1}, Landroidx/lifecycle/OooO0oo$OooO00o;->OooO0o()Landroidx/lifecycle/OooO0oo$OooO0O0;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/lifecycle/OooOO0o;->OooOOOo(Landroidx/lifecycle/OooO0oo$OooO0O0;)V

    return-void
.end method

.method public OooOOO(Landroidx/lifecycle/OooO0oo$OooO0O0;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Override [currentState]."
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const-string v0, "state"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "markState"

    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOO0o;->OooO(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Landroidx/lifecycle/OooOO0o;->OooOOoo(Landroidx/lifecycle/OooO0oo$OooO0O0;)V

    return-void
.end method

.method public final OooOOO0()Z
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/bo;->size()I

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/bo;->OooO0O0()Ljava/util/Map$Entry;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/lifecycle/OooOO0o$OooO0O0;

    invoke-virtual {v0}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    move-result-object v0

    iget-object v2, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    invoke-virtual {v2}, Lcom/ninja/engine/bo;->OooO0o0()Ljava/util/Map$Entry;

    move-result-object v2

    invoke-static {v2}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/lifecycle/OooOO0o$OooO0O0;

    invoke-virtual {v2}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    move-result-object v2

    if-ne v0, v2, :cond_1

    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0Oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    if-ne v0, v2, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public final OooOOOo(Landroidx/lifecycle/OooO0oo$OooO0O0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0Oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo00:Landroidx/lifecycle/OooO0oo$OooO0O0;

    if-ne v0, v1, :cond_2

    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOOoo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    if-eq p1, v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "no event down from "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0Oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " in component "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0o0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    :goto_0
    iput-object p1, p0, Landroidx/lifecycle/OooOO0o;->OooO0Oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    iget-boolean p1, p0, Landroidx/lifecycle/OooOO0o;->OooO0oO:Z

    const/4 v0, 0x1

    if-nez p1, :cond_5

    iget p1, p0, Landroidx/lifecycle/OooOO0o;->OooO0o:I

    if-eqz p1, :cond_3

    goto :goto_1

    :cond_3
    iput-boolean v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0oO:Z

    invoke-virtual {p0}, Landroidx/lifecycle/OooOO0o;->OooOo00()V

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/lifecycle/OooOO0o;->OooO0oO:Z

    iget-object p1, p0, Landroidx/lifecycle/OooOO0o;->OooO0Oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOOoo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    if-ne p1, v0, :cond_4

    new-instance p1, Lcom/ninja/engine/oOoo0o0;

    invoke-direct {p1}, Lcom/ninja/engine/oOoo0o0;-><init>()V

    iput-object p1, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    :cond_4
    return-void

    :cond_5
    :goto_1
    iput-boolean v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0oo:Z

    return-void
.end method

.method public final OooOOo(Landroidx/lifecycle/OooO0oo$OooO0O0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final OooOOo0()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    return-void
.end method

.method public OooOOoo(Landroidx/lifecycle/OooO0oo$OooO0O0;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "state"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "setCurrentState"

    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOO0o;->OooO(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Landroidx/lifecycle/OooOO0o;->OooOOOo(Landroidx/lifecycle/OooO0oo$OooO0O0;)V

    return-void
.end method

.method public final OooOo00()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooOO0o;->OooO0o0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/O0O000O;

    if-eqz v0, :cond_3

    :cond_0
    :goto_0
    invoke-virtual {p0}, Landroidx/lifecycle/OooOO0o;->OooOOO0()Z

    move-result v1

    const/4 v2, 0x0

    iput-boolean v2, p0, Landroidx/lifecycle/OooOO0o;->OooO0oo:Z

    if-nez v1, :cond_2

    iget-object v1, p0, Landroidx/lifecycle/OooOO0o;->OooO0Oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    iget-object v2, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    invoke-virtual {v2}, Lcom/ninja/engine/bo;->OooO0O0()Ljava/util/Map$Entry;

    move-result-object v2

    invoke-static {v2}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/lifecycle/OooOO0o$OooO0O0;

    invoke-virtual {v2}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v1

    if-gez v1, :cond_1

    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOO0o;->OooO0o(Lcom/ninja/engine/O0O000O;)V

    :cond_1
    iget-object v1, p0, Landroidx/lifecycle/OooOO0o;->OooO0OO:Lcom/ninja/engine/oOoo0o0;

    invoke-virtual {v1}, Lcom/ninja/engine/bo;->OooO0o0()Ljava/util/Map$Entry;

    move-result-object v1

    iget-boolean v2, p0, Landroidx/lifecycle/OooOO0o;->OooO0oo:Z

    if-nez v2, :cond_0

    if-eqz v1, :cond_0

    iget-object v2, p0, Landroidx/lifecycle/OooOO0o;->OooO0Oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/lifecycle/OooOO0o$OooO0O0;

    invoke-virtual {v1}, Landroidx/lifecycle/OooOO0o$OooO0O0;->OooO0OO()Landroidx/lifecycle/OooO0oo$OooO0O0;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v1

    if-lez v1, :cond_0

    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOO0o;->OooOO0(Lcom/ninja/engine/O0O000O;)V

    goto :goto_0

    :cond_2
    return-void

    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
