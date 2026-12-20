.class public final Lcom/ninja/engine/oo0oOOo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oo0oOOo$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOO0o:Ljava/lang/String; = "badge"


# instance fields
.field public final OooO:I

.field public final OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

.field public final OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

.field public final OooO0OO:F

.field public final OooO0Oo:F

.field public final OooO0o:F

.field public final OooO0o0:F

.field public final OooO0oO:F

.field public final OooO0oo:F

.field public final OooOO0:I

.field public OooOO0O:I


# direct methods
.method public constructor <init>(Landroid/content/Context;IIILcom/ninja/engine/oo0oOOo$OooO00o;)V
    .locals 5
    .param p2    # I
        .annotation build Lcom/ninja/engine/EK;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param
    .param p5    # Lcom/ninja/engine/oo0oOOo$OooO00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/oo0oOOo$OooO00o;

    invoke-direct {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    if-nez p5, :cond_0

    new-instance p5, Lcom/ninja/engine/oo0oOOo$OooO00o;

    invoke-direct {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;-><init>()V

    :cond_0
    if-eqz p2, :cond_1

    invoke-static {p5, p2}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooO0O0(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    :cond_1
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooO00o(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    move-result p2

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/oo0oOOo;->OooO0OO(Landroid/content/Context;III)Landroid/content/res/TypedArray;

    move-result-object p2

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00OoOO0:I

    const/4 v1, -0x1

    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p4

    int-to-float p4, p4

    iput p4, p0, Lcom/ninja/engine/oo0oOOo;->OooO0OO:F

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    sget v2, Lcom/ninja/engine/ak$OooO0o;->o0Oo0Oo:I

    invoke-virtual {p4, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p4

    iput p4, p0, Lcom/ninja/engine/oo0oOOo;->OooO:I

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    sget v2, Lcom/ninja/engine/ak$OooO0o;->o0Oo0Ooo:I

    invoke-virtual {p4, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p4

    iput p4, p0, Lcom/ninja/engine/oo0oOOo;->OooOO0:I

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00Ooo0o:I

    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p4

    int-to-float p4, p4

    iput p4, p0, Lcom/ninja/engine/oo0oOOo;->OooO0Oo:F

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00Ooo0:I

    sget v2, Lcom/ninja/engine/ak$OooO0o;->o00O00:I

    invoke-virtual {p3, v2}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v2

    invoke-virtual {p2, p4, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p4

    iput p4, p0, Lcom/ninja/engine/oo0oOOo;->OooO0o0:F

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00OooOO:I

    sget v2, Lcom/ninja/engine/ak$OooO0o;->o00O00Oo:I

    invoke-virtual {p3, v2}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v2

    invoke-virtual {p2, p4, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p4

    iput p4, p0, Lcom/ninja/engine/oo0oOOo;->OooO0oO:F

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00OoO:I

    sget v2, Lcom/ninja/engine/ak$OooO0o;->o00O00:I

    invoke-virtual {p3, v2}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v2

    invoke-virtual {p2, p4, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p4

    iput p4, p0, Lcom/ninja/engine/oo0oOOo;->OooO0o:F

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00Ooo0O:I

    sget v2, Lcom/ninja/engine/ak$OooO0o;->o00O00Oo:I

    invoke-virtual {p3, v2}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v2

    invoke-virtual {p2, p4, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p4

    iput p4, p0, Lcom/ninja/engine/oo0oOOo;->OooO0oo:F

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00o000O:I

    const/4 v2, 0x1

    invoke-virtual {p2, p4, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p4

    iput p4, p0, Lcom/ninja/engine/oo0oOOo;->OooOO0O:I

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooO0oO(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    move-result p4

    const/4 v3, -0x2

    if-ne p4, v3, :cond_2

    const/16 p4, 0xff

    goto :goto_0

    :cond_2
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooO0oO(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    move-result p4

    :goto_0
    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOO0O(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0o(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    move-result p4

    const/4 v4, 0x0

    if-eq p4, v3, :cond_3

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0o(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    move-result p4

    :goto_1
    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    goto :goto_2

    :cond_3
    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00o000:I

    invoke-virtual {p2, p4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p4

    if-eqz p4, :cond_4

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00o000:I

    invoke-virtual {p2, p4, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p4

    goto :goto_1

    :cond_4
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    :goto_2
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooooO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/String;

    move-result-object p4

    if-eqz p4, :cond_5

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooooO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/String;

    move-result-object p4

    :goto_3
    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Ooooooo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/String;)Ljava/lang/String;

    goto :goto_4

    :cond_5
    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00OoOOo:I

    invoke-virtual {p2, p4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p4

    if-eqz p4, :cond_6

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00OoOOo:I

    invoke-virtual {p2, p4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p4

    goto :goto_3

    :cond_6
    :goto_4
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o0OoOo0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/CharSequence;

    move-result-object p4

    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->ooOO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00O0O(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/CharSequence;

    move-result-object p4

    if-nez p4, :cond_7

    sget p4, Lcom/ninja/engine/ak$OooOOO0;->o00000oO:I

    invoke-virtual {p1, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p4

    goto :goto_5

    :cond_7
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00O0O(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/CharSequence;

    move-result-object p4

    :goto_5
    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00Oo0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00Ooo(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    move-result p4

    if-nez p4, :cond_8

    sget p4, Lcom/ninja/engine/ak$OooOO0o;->OooO00o:I

    goto :goto_6

    :cond_8
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00Ooo(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    move-result p4

    :goto_6
    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00o0O(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00ooo(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    move-result p4

    if-nez p4, :cond_9

    sget p4, Lcom/ninja/engine/ak$OooOOO0;->o0000OOo:I

    goto :goto_7

    :cond_9
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00ooo(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    move-result p4

    :goto_7
    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->oo000o(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00oO0o(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Boolean;

    move-result-object p4

    if-eqz p4, :cond_b

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00oO0o(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Boolean;

    move-result-object p4

    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p4

    if-eqz p4, :cond_a

    goto :goto_8

    :cond_a
    const/4 v2, 0x0

    :cond_b
    :goto_8
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p4

    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00oO0O(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o0ooOO0(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    move-result p4

    if-ne p4, v3, :cond_c

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00Ooooo:I

    invoke-virtual {p2, p4, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p4

    goto :goto_9

    :cond_c
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o0ooOO0(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    move-result p4

    :goto_9
    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o0ooOOo(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooO0oo(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    move-result p4

    if-ne p4, v3, :cond_d

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00o0000:I

    invoke-virtual {p2, p4, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p4

    goto :goto_a

    :cond_d
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooO0oo(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    move-result p4

    :goto_a
    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooO(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOO0o(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p4

    if-nez p4, :cond_e

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00OoOO:I

    sget v1, Lcom/ninja/engine/ak$OooOOO;->o0O000:I

    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p4

    goto :goto_b

    :cond_e
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOO0o(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p4

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p4

    :goto_b
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOOO0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOOo(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p4

    if-nez p4, :cond_f

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00OoOOO:I

    invoke-virtual {p2, p4, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p4

    goto :goto_c

    :cond_f
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOOo(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p4

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p4

    :goto_c
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOoO0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p4

    if-nez p4, :cond_10

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00OooO0:I

    sget v1, Lcom/ninja/engine/ak$OooOOO;->o0O000:I

    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p4

    goto :goto_d

    :cond_10
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOoO0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p4

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p4

    :goto_d
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOoO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOoOO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p4

    if-nez p4, :cond_11

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00OooO:I

    invoke-virtual {p2, p4, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p4

    goto :goto_e

    :cond_11
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOoOO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p4

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p4

    :goto_e
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOoo0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOoo(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p4

    if-nez p4, :cond_12

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00OoO0:I

    invoke-static {p1, p2, p4}, Lcom/ninja/engine/oo0oOOo;->Oooo0O0(Landroid/content/Context;Landroid/content/res/TypedArray;I)I

    move-result p4

    goto :goto_f

    :cond_12
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOoo(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p4

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p4

    :goto_f
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOooO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOooo(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p4

    if-nez p4, :cond_13

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00OoOo0:I

    sget v1, Lcom/ninja/engine/ak$OooOOO;->o0OOO00:I

    invoke-virtual {p2, p4, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p4

    goto :goto_10

    :cond_13
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOooo(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p4

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p4

    :goto_10
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    invoke-static {v0, p4}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo000(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo00O(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p4

    if-eqz p4, :cond_14

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo00O(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    :goto_11
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo00o(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    goto :goto_13

    :cond_14
    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00OoOo:I

    invoke-virtual {p2, p4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p4

    if-eqz p4, :cond_15

    sget p4, Lcom/ninja/engine/ak$OooOOOO;->o00OoOo:I

    invoke-static {p1, p2, p4}, Lcom/ninja/engine/oo0oOOo;->Oooo0O0(Landroid/content/Context;Landroid/content/res/TypedArray;I)I

    move-result p1

    :goto_12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_11

    :cond_15
    new-instance p4, Lcom/ninja/engine/py;

    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOooo(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-direct {p4, p1, v1}, Lcom/ninja/engine/py;-><init>(Landroid/content/Context;I)V

    invoke-virtual {p4}, Lcom/ninja/engine/py;->OooO()Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result p1

    goto :goto_12

    :goto_13
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    if-nez p1, :cond_16

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o00OoO0o:I

    const p4, 0x800035

    invoke-virtual {p2, p1, p4}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p1

    goto :goto_14

    :cond_16
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    :goto_14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0O0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0OO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    if-nez p1, :cond_17

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o00Ooo00:I

    sget p4, Lcom/ninja/engine/ak$OooO0o;->o0Oo0OoO:I

    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p4

    invoke-virtual {p2, p1, p4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    goto :goto_15

    :cond_17
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0OO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    :goto_15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0o0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0oO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    if-nez p1, :cond_18

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o00OoOoo:I

    sget p4, Lcom/ninja/engine/ak$OooO0o;->o00O00o:I

    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p3

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    goto :goto_16

    :cond_18
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0oO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    :goto_16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0oo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooO00(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    if-nez p1, :cond_19

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o00OooOo:I

    invoke-virtual {p2, p1, v4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result p1

    goto :goto_17

    :cond_19
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooO00(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    :goto_17
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooO0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooO0O(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    if-nez p1, :cond_1a

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o00o000o:I

    invoke-virtual {p2, p1, v4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result p1

    goto :goto_18

    :cond_1a
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooO0O(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    :goto_18
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOO0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    if-nez p1, :cond_1b

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o0O00o0:I

    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooO00(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result p1

    goto :goto_19

    :cond_1b
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOO0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    :goto_19
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o000oOoO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOOO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    if-nez p1, :cond_1c

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oo00oO:I

    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooO0O(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result p1

    goto :goto_1a

    :cond_1c
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOOO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    :goto_1a
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOOo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOo0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    if-nez p1, :cond_1d

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o00OoooO:I

    invoke-virtual {p2, p1, v4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result p1

    goto :goto_1b

    :cond_1d
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOo0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    :goto_1b
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOoO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOoo(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    if-nez p1, :cond_1e

    const/4 p1, 0x0

    goto :goto_1c

    :cond_1e
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOoo(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    :goto_1c
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Ooooo00(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Ooooo0o(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    if-nez p1, :cond_1f

    const/4 p1, 0x0

    goto :goto_1d

    :cond_1f
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Ooooo0o(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    :goto_1d
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooooO0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooooOO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Boolean;

    move-result-object p1

    if-nez p1, :cond_20

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o00OoO00:I

    invoke-virtual {p2, p1, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    goto :goto_1e

    :cond_20
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooooOO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    :goto_1e
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooooOo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooooo0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/util/Locale;

    move-result-object p1

    if-nez p1, :cond_22

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x18

    if-lt p1, p2, :cond_21

    invoke-static {}, Lcom/ninja/engine/o0O0oOOO;->OooO00o()Ljava/util/Locale$Category;

    move-result-object p1

    invoke-static {p1}, Lcom/ninja/engine/o0O0oOo0;->OooO00o(Ljava/util/Locale$Category;)Ljava/util/Locale;

    move-result-object p1

    goto :goto_1f

    :cond_21
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object p1

    :goto_1f
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooooo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/util/Locale;)Ljava/util/Locale;

    goto :goto_20

    :cond_22
    invoke-static {p5}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooooo0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/util/Locale;

    move-result-object p1

    goto :goto_1f

    :goto_20
    iput-object p5, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    return-void
.end method

.method public static Oooo0O0(Landroid/content/Context;Landroid/content/res/TypedArray;I)I
    .locals 0
    .param p1    # Landroid/content/res/TypedArray;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/yw;
        .end annotation
    .end param

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/i5;->OooO00o(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method


# virtual methods
.method public OooO()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0OO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooO00o()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oo0oOOo;->Oooooo0(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public OooO0O0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oo0oOOo;->OoooooO(Ljava/lang/String;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final OooO0OO(Landroid/content/Context;III)Landroid/content/res/TypedArray;
    .locals 7
    .param p2    # I
        .annotation build Lcom/ninja/engine/EK;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    const-string v1, "badge"

    .line 5
    .line 6
    invoke-static {p1, p2, v1}, Lcom/ninja/engine/oOOOoOOo;->OooOO0O(Landroid/content/Context;ILjava/lang/CharSequence;)Landroid/util/AttributeSet;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-interface {p2}, Landroid/util/AttributeSet;->getStyleAttribute()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    move-object v2, p2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p2, 0x0

    .line 17
    move-object v2, p2

    .line 18
    const/4 v1, 0x0

    .line 19
    :goto_0
    if-nez v1, :cond_1

    .line 20
    .line 21
    move v5, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v5, v1

    .line 24
    :goto_1
    sget-object v3, Lcom/ninja/engine/ak$OooOOOO;->o00Oo:[I

    .line 25
    .line 26
    new-array v6, v0, [I

    .line 27
    .line 28
    move-object v1, p1

    .line 29
    move v4, p3

    .line 30
    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/Ry;->OooOO0O(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public OooO0Oo()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
        unit = 0x1
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOoo(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooO0o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooO0oO(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0o0()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
        unit = 0x1
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Ooooo0o(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooO0oO()I
    .locals 1
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOoo(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooO0oo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOO0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOOo(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOO0O()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOO0o(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOO0o()I
    .locals 1
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo00O(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOOO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOoOO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOOO0()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0oO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOOOO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOoO0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOOOo()I
    .locals 1
    .annotation build Lcom/ninja/engine/dw;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00ooo(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOOo()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00O0O(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOOo0()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o0OoOo0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOOoo()I
    .locals 1
    .annotation build Lcom/ninja/engine/lg;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00Ooo(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooO0oo(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOo0()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
        unit = 0x1
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooO00(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOo00()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
        unit = 0x1
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOO0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOo0O()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
        unit = 0x1
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOo0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOo0o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o0ooOO0(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOoO()Ljava/util/Locale;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooooo0(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOoO0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0o(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOoOO()Lcom/ninja/engine/oo0oOOo$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOoo()I
    .locals 1
    .annotation build Lcom/ninja/engine/ww;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOooo(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOoo0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooooO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOooO()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
        unit = 0x1
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOOO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOooo()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
        unit = 0x1
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooO0O(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public Oooo(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0O0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0O0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public Oooo0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00oO0o(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public Oooo000()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0o(Lcom/ninja/engine/oo0oOOo$OooO00o;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return v0
.end method

.method public Oooo00O()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooooO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public Oooo00o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooooOO(Lcom/ninja/engine/oo0oOOo$OooO00o;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public Oooo0OO(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
            unit = 0x1
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Ooooo00(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Ooooo00(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public Oooo0o(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOO0O(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOO0O(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public Oooo0o0(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
            unit = 0x1
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooooO0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooooO0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public Oooo0oO(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooooOo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooooOo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public Oooo0oo(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOooO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOooO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public OoooO(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo00o(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo00o(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public OoooO0(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public OoooO00(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0o0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0o0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public OoooO0O(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOOO0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOOO0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public OoooOO0(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0oo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo0oo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public OoooOOO(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOoO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOoO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public OoooOOo(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->oo000o(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->oo000o(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OoooOo0(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->ooOO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->ooOO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OoooOoO(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00Oo0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00Oo0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OoooOoo(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/lg;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00o0O(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00o0O(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public Ooooo00(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
            unit = 0x1
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o000oOoO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o000oOoO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public Ooooo0o(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
            unit = 0x1
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooO0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooO0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public OooooO0(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
            unit = 0x1
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOoO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOoO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public OooooOO(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o0ooOOo(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o0ooOOo(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooooOo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooO(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooO(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public Oooooo(Ljava/util/Locale;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooooo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/util/Locale;)Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooooo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/util/Locale;)Ljava/util/Locale;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public Oooooo0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo(Lcom/ninja/engine/oo0oOOo$OooO00o;I)I

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OoooooO(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Ooooooo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Ooooooo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public Ooooooo(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo000(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->Oooo000(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public o000oOoO(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOoo0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OooOoo0(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public o00O0O(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00oO0O(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->o00oO0O(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public o0OoOo0(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
            unit = 0x1
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOOo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooOOo(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public ooOO(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
            unit = 0x1
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO00o:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOo;->OooO0O0:Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo$OooO00o;->OoooO(Lcom/ninja/engine/oo0oOOo$OooO00o;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    return-void
.end method
