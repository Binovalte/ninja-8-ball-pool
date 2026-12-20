.class public final Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ra$OooO0O0$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ra$OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0Oo"
.end annotation


# static fields
.field public static final OooO:Ljava/lang/String; = "cancelLabel"

.field public static final OooO0o:Ljava/lang/String; = "flags"

.field public static final OooO0o0:Ljava/lang/String; = "android.wearable.EXTENSIONS"

.field public static final OooO0oO:Ljava/lang/String; = "inProgressLabel"

.field public static final OooO0oo:Ljava/lang/String; = "confirmLabel"

.field public static final OooOO0:I = 0x1

.field public static final OooOO0O:I = 0x2

.field public static final OooOO0o:I = 0x4

.field public static final OooOOO0:I = 0x1


# instance fields
.field public OooO00o:I

.field public OooO0O0:Ljava/lang/CharSequence;

.field public OooO0OO:Ljava/lang/CharSequence;

.field public OooO0Oo:Ljava/lang/CharSequence;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO00o:I

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/ra$OooO0O0;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/ra$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO00o:I

    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0;->OooO0Oo()Landroid/os/Bundle;

    move-result-object p1

    const-string v1, "android.wearable.EXTENSIONS"

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_0

    const-string v1, "flags"

    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO00o:I

    const-string v0, "inProgressLabel"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0O0:Ljava/lang/CharSequence;

    const-string v0, "confirmLabel"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0OO:Ljava/lang/CharSequence;

    const-string v0, "cancelLabel"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0Oo:Ljava/lang/CharSequence;

    :cond_0
    return-void
.end method


# virtual methods
.method public OooO(Z)Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooOO0o(IZ)V

    .line 3
    .line 4
    .line 5
    return-object p0
.end method

.method public OooO00o(Lcom/ninja/engine/ra$OooO0O0$OooO00o;)Lcom/ninja/engine/ra$OooO0O0$OooO00o;
    .locals 3
    .param p1    # Lcom/ninja/engine/ra$OooO0O0$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO00o:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-eq v1, v2, :cond_0

    .line 10
    .line 11
    const-string v2, "flags"

    .line 12
    .line 13
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0O0:Ljava/lang/CharSequence;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    const-string v2, "inProgressLabel"

    .line 21
    .line 22
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0OO:Ljava/lang/CharSequence;

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    const-string v2, "confirmLabel"

    .line 30
    .line 31
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0Oo:Ljava/lang/CharSequence;

    .line 35
    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    const-string v2, "cancelLabel"

    .line 39
    .line 40
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    :cond_3
    invoke-virtual {p1}, Lcom/ninja/engine/ra$OooO0O0$OooO00o;->OooO0oO()Landroid/os/Bundle;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const-string v2, "android.wearable.EXTENSIONS"

    .line 48
    .line 49
    invoke-virtual {v1, v2, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 50
    .line 51
    .line 52
    return-object p1
.end method

.method public OooO0O0()Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO00o:I

    .line 7
    .line 8
    iput v1, v0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO00o:I

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0O0:Ljava/lang/CharSequence;

    .line 11
    .line 12
    iput-object v1, v0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0O0:Ljava/lang/CharSequence;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0OO:Ljava/lang/CharSequence;

    .line 15
    .line 16
    iput-object v1, v0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0OO:Ljava/lang/CharSequence;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0Oo:Ljava/lang/CharSequence;

    .line 19
    .line 20
    iput-object v1, v0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0Oo:Ljava/lang/CharSequence;

    .line 21
    .line 22
    return-object v0
.end method

.method public OooO0OO()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0Oo:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0OO:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO00o:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public OooO0o0()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO00o:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public OooO0oO()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0O0:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oo()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO00o:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    return v1
.end method

.method public OooOO0(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0Oo:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOO0O(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0OO:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method

.method public final OooOO0o(IZ)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget p2, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO00o:I

    .line 4
    .line 5
    or-int/2addr p1, p2

    .line 6
    :goto_0
    iput p1, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO00o:I

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    iget p2, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO00o:I

    .line 10
    .line 11
    not-int p1, p1

    .line 12
    and-int/2addr p1, p2

    .line 13
    goto :goto_0

    .line 14
    :goto_1
    return-void
.end method

.method public OooOOO(Z)Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooOO0o(IZ)V

    .line 3
    .line 4
    .line 5
    return-object p0
.end method

.method public OooOOO0(Z)Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooOO0o(IZ)V

    .line 3
    .line 4
    .line 5
    return-object p0
.end method

.method public OooOOOO(Ljava/lang/CharSequence;)Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0O0:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;->OooO0O0()Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
