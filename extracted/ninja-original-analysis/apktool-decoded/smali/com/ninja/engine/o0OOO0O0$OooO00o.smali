.class public final Lcom/ninja/engine/o0OOO0O0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0OOO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# instance fields
.field public OooO00o:Z

.field public OooO0O0:I

.field public OooO0OO:Lcom/ninja/engine/ty;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/o0OOO0O0;->OooOO0(Ljava/util/Locale;)Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO0OO(Z)V

    return-void
.end method

.method public constructor <init>(Ljava/util/Locale;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lcom/ninja/engine/o0OOO0O0;->OooOO0(Ljava/util/Locale;)Z

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO0OO(Z)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO0OO(Z)V

    return-void
.end method

.method public static OooO0O0(Z)Lcom/ninja/engine/o0OOO0O0;
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    sget-object p0, Lcom/ninja/engine/o0OOO0O0;->OooOOOo:Lcom/ninja/engine/o0OOO0O0;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object p0, Lcom/ninja/engine/o0OOO0O0;->OooOOOO:Lcom/ninja/engine/o0OOO0O0;

    .line 7
    .line 8
    :goto_0
    return-object p0
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/o0OOO0O0;
    .locals 4

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO0O0:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO0OO:Lcom/ninja/engine/ty;

    .line 7
    .line 8
    sget-object v1, Lcom/ninja/engine/o0OOO0O0;->OooO0Oo:Lcom/ninja/engine/ty;

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget-boolean v0, p0, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO00o:Z

    .line 13
    .line 14
    invoke-static {v0}, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO0O0(Z)Lcom/ninja/engine/o0OOO0O0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0

    .line 19
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0OOO0O0;

    .line 20
    .line 21
    iget-boolean v1, p0, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO00o:Z

    .line 22
    .line 23
    iget v2, p0, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO0O0:I

    .line 24
    .line 25
    iget-object v3, p0, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO0OO:Lcom/ninja/engine/ty;

    .line 26
    .line 27
    invoke-direct {v0, v1, v2, v3}, Lcom/ninja/engine/o0OOO0O0;-><init>(ZILcom/ninja/engine/ty;)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public final OooO0OO(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO00o:Z

    .line 2
    .line 3
    sget-object p1, Lcom/ninja/engine/o0OOO0O0;->OooO0Oo:Lcom/ninja/engine/ty;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO0OO:Lcom/ninja/engine/ty;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    iput p1, p0, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO0O0:I

    .line 9
    .line 10
    return-void
.end method

.method public OooO0Oo(Lcom/ninja/engine/ty;)Lcom/ninja/engine/o0OOO0O0$OooO00o;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO0OO:Lcom/ninja/engine/ty;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0o0(Z)Lcom/ninja/engine/o0OOO0O0$OooO00o;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget p1, p0, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO0O0:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    :goto_0
    iput p1, p0, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO0O0:I

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget p1, p0, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO0O0:I

    .line 11
    .line 12
    and-int/lit8 p1, p1, -0x3

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :goto_1
    return-object p0
.end method
