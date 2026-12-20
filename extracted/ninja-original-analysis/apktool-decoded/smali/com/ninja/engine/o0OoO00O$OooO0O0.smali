.class public Lcom/ninja/engine/o0OoO00O$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/iz$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0OoO00O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/iz$OooO00o<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/uz$OooO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/uz$OooO00o<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooO0O0:Landroid/util/SparseBooleanArray;

.field public OooO0OO:I

.field public OooO0Oo:I

.field public OooO0o:I

.field public OooO0o0:I

.field public final synthetic OooO0oO:Lcom/ninja/engine/o0OoO00O;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0OoO00O;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO:Lcom/ninja/engine/o0OoO00O;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroid/util/SparseBooleanArray;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0O0:Landroid/util/SparseBooleanArray;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final OooO(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0O0:Landroid/util/SparseBooleanArray;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO00o(IIIII)V
    .locals 1

    .line 1
    if-le p1, p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oo(I)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-virtual {p0, p2}, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oo(I)I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    invoke-virtual {p0, p3}, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oo(I)I

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    iput p3, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0o0:I

    .line 17
    .line 18
    invoke-virtual {p0, p4}, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oo(I)I

    .line 19
    .line 20
    .line 21
    move-result p3

    .line 22
    iput p3, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0o:I

    .line 23
    .line 24
    const/4 p4, 0x0

    .line 25
    const/4 v0, 0x1

    .line 26
    if-ne p5, v0, :cond_1

    .line 27
    .line 28
    iget p1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0o0:I

    .line 29
    .line 30
    invoke-virtual {p0, p1, p2, p5, v0}, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooOO0o(IIIZ)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO:Lcom/ninja/engine/o0OoO00O;

    .line 34
    .line 35
    iget p1, p1, Lcom/ninja/engine/o0OoO00O;->OooO0O0:I

    .line 36
    .line 37
    add-int/2addr p2, p1

    .line 38
    iget p1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0o:I

    .line 39
    .line 40
    invoke-virtual {p0, p2, p1, p5, p4}, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooOO0o(IIIZ)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {p0, p1, p3, p5, p4}, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooOO0o(IIIZ)V

    .line 45
    .line 46
    .line 47
    iget p2, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0o0:I

    .line 48
    .line 49
    iget-object p3, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO:Lcom/ninja/engine/o0OoO00O;

    .line 50
    .line 51
    iget p3, p3, Lcom/ninja/engine/o0OoO00O;->OooO0O0:I

    .line 52
    .line 53
    sub-int/2addr p1, p3

    .line 54
    invoke-virtual {p0, p2, p1, p5, v0}, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooOO0o(IIIZ)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/uz$OooO00o;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/uz$OooO00o<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO:Lcom/ninja/engine/o0OoO00O;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/o0OoO00O;->OooO0OO:Lcom/ninja/engine/o0OoO00O$OooO0OO;

    .line 4
    .line 5
    iget-object v1, p1, Lcom/ninja/engine/uz$OooO00o;->OooO00o:[Ljava/lang/Object;

    .line 6
    .line 7
    iget v2, p1, Lcom/ninja/engine/uz$OooO00o;->OooO0OO:I

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/o0OoO00O$OooO0OO;->OooO0OO([Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO00o:Lcom/ninja/engine/uz$OooO00o;

    .line 13
    .line 14
    iput-object v0, p1, Lcom/ninja/engine/uz$OooO00o;->OooO0Oo:Lcom/ninja/engine/uz$OooO00o;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO00o:Lcom/ninja/engine/uz$OooO00o;

    .line 17
    .line 18
    return-void
.end method

.method public OooO0OO(II)V
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0o0()Lcom/ninja/engine/uz$OooO00o;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput p1, v0, Lcom/ninja/engine/uz$OooO00o;->OooO0O0:I

    .line 13
    .line 14
    iget-object v1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO:Lcom/ninja/engine/o0OoO00O;

    .line 15
    .line 16
    iget v1, v1, Lcom/ninja/engine/o0OoO00O;->OooO0O0:I

    .line 17
    .line 18
    iget v2, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0Oo:I

    .line 19
    .line 20
    sub-int/2addr v2, p1

    .line 21
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iput p1, v0, Lcom/ninja/engine/uz$OooO00o;->OooO0OO:I

    .line 26
    .line 27
    iget-object v1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO:Lcom/ninja/engine/o0OoO00O;

    .line 28
    .line 29
    iget-object v1, v1, Lcom/ninja/engine/o0OoO00O;->OooO0OO:Lcom/ninja/engine/o0OoO00O$OooO0OO;

    .line 30
    .line 31
    iget-object v2, v0, Lcom/ninja/engine/uz$OooO00o;->OooO00o:[Ljava/lang/Object;

    .line 32
    .line 33
    iget v3, v0, Lcom/ninja/engine/uz$OooO00o;->OooO0O0:I

    .line 34
    .line 35
    invoke-virtual {v1, v2, v3, p1}, Lcom/ninja/engine/o0OoO00O$OooO0OO;->OooO00o([Ljava/lang/Object;II)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0o(Lcom/ninja/engine/uz$OooO00o;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public OooO0Oo(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0OO:I

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0O0:Landroid/util/SparseBooleanArray;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->clear()V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO:Lcom/ninja/engine/o0OoO00O;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/ninja/engine/o0OoO00O;->OooO0OO:Lcom/ninja/engine/o0OoO00O$OooO0OO;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/ninja/engine/o0OoO00O$OooO0OO;->OooO0Oo()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iput p1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0Oo:I

    .line 17
    .line 18
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO:Lcom/ninja/engine/o0OoO00O;

    .line 19
    .line 20
    iget-object v0, v0, Lcom/ninja/engine/o0OoO00O;->OooO0o:Lcom/ninja/engine/iz$OooO0O0;

    .line 21
    .line 22
    iget v1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0OO:I

    .line 23
    .line 24
    invoke-interface {v0, v1, p1}, Lcom/ninja/engine/iz$OooO0O0;->OooO0OO(II)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final OooO0o(Lcom/ninja/engine/uz$OooO00o;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/uz$OooO00o<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0O0:Landroid/util/SparseBooleanArray;

    .line 2
    .line 3
    iget v1, p1, Lcom/ninja/engine/uz$OooO00o;->OooO0O0:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO:Lcom/ninja/engine/o0OoO00O;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/ninja/engine/o0OoO00O;->OooO0o:Lcom/ninja/engine/iz$OooO0O0;

    .line 12
    .line 13
    iget v1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0OO:I

    .line 14
    .line 15
    invoke-interface {v0, v1, p1}, Lcom/ninja/engine/iz$OooO0O0;->OooO00o(ILcom/ninja/engine/uz$OooO00o;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final OooO0o0()Lcom/ninja/engine/uz$OooO00o;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/uz$OooO00o<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO00o:Lcom/ninja/engine/uz$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, v0, Lcom/ninja/engine/uz$OooO00o;->OooO0Oo:Lcom/ninja/engine/uz$OooO00o;

    .line 6
    .line 7
    iput-object v1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO00o:Lcom/ninja/engine/uz$OooO00o;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Lcom/ninja/engine/uz$OooO00o;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO:Lcom/ninja/engine/o0OoO00O;

    .line 13
    .line 14
    iget-object v2, v1, Lcom/ninja/engine/o0OoO00O;->OooO00o:Ljava/lang/Class;

    .line 15
    .line 16
    iget v1, v1, Lcom/ninja/engine/o0OoO00O;->OooO0O0:I

    .line 17
    .line 18
    invoke-direct {v0, v2, v1}, Lcom/ninja/engine/uz$OooO00o;-><init>(Ljava/lang/Class;I)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final OooO0oO(I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO:Lcom/ninja/engine/o0OoO00O;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/o0OoO00O;->OooO0OO:Lcom/ninja/engine/o0OoO00O$OooO0OO;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/o0OoO00O$OooO0OO;->OooO0O0()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0O0:Landroid/util/SparseBooleanArray;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/util/SparseBooleanArray;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-lt v1, v0, :cond_3

    .line 16
    .line 17
    iget-object v1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0O0:Landroid/util/SparseBooleanArray;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v1, v2}, Landroid/util/SparseBooleanArray;->keyAt(I)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    iget-object v2, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0O0:Landroid/util/SparseBooleanArray;

    .line 25
    .line 26
    invoke-virtual {v2}, Landroid/util/SparseBooleanArray;->size()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    const/4 v4, 0x1

    .line 31
    sub-int/2addr v3, v4

    .line 32
    invoke-virtual {v2, v3}, Landroid/util/SparseBooleanArray;->keyAt(I)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    iget v3, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0o0:I

    .line 37
    .line 38
    sub-int/2addr v3, v1

    .line 39
    iget v5, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0o:I

    .line 40
    .line 41
    sub-int v5, v2, v5

    .line 42
    .line 43
    if-lez v3, :cond_1

    .line 44
    .line 45
    if-ge v3, v5, :cond_0

    .line 46
    .line 47
    const/4 v6, 0x2

    .line 48
    if-ne p1, v6, :cond_1

    .line 49
    .line 50
    :cond_0
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooOO0O(I)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    if-lez v5, :cond_3

    .line 55
    .line 56
    if-lt v3, v5, :cond_2

    .line 57
    .line 58
    if-ne p1, v4, :cond_3

    .line 59
    .line 60
    :cond_2
    invoke-virtual {p0, v2}, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooOO0O(I)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_3
    return-void
.end method

.method public final OooO0oo(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO:Lcom/ninja/engine/o0OoO00O;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/o0OoO00O;->OooO0O0:I

    .line 4
    .line 5
    rem-int v0, p1, v0

    .line 6
    .line 7
    sub-int/2addr p1, v0

    .line 8
    return p1
.end method

.method public final varargs OooOO0(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "[BKGR] "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {p1, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final OooOO0O(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0O0:Landroid/util/SparseBooleanArray;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseBooleanArray;->delete(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO:Lcom/ninja/engine/o0OoO00O;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/ninja/engine/o0OoO00O;->OooO0o:Lcom/ninja/engine/iz$OooO0O0;

    .line 9
    .line 10
    iget v1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0OO:I

    .line 11
    .line 12
    invoke-interface {v0, v1, p1}, Lcom/ninja/engine/iz$OooO0O0;->OooO0O0(II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final OooOO0o(IIIZ)V
    .locals 3

    .line 1
    move v0, p1

    .line 2
    :goto_0
    if-gt v0, p2, :cond_1

    .line 3
    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    add-int v1, p2, p1

    .line 7
    .line 8
    sub-int/2addr v1, v0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    move v1, v0

    .line 11
    :goto_1
    iget-object v2, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO:Lcom/ninja/engine/o0OoO00O;

    .line 12
    .line 13
    iget-object v2, v2, Lcom/ninja/engine/o0OoO00O;->OooO0oO:Lcom/ninja/engine/iz$OooO00o;

    .line 14
    .line 15
    invoke-interface {v2, v1, p3}, Lcom/ninja/engine/iz$OooO00o;->OooO0OO(II)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/ninja/engine/o0OoO00O$OooO0O0;->OooO0oO:Lcom/ninja/engine/o0OoO00O;

    .line 19
    .line 20
    iget v1, v1, Lcom/ninja/engine/o0OoO00O;->OooO0O0:I

    .line 21
    .line 22
    add-int/2addr v0, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return-void
.end method
