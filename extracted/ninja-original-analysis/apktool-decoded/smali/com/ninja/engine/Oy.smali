.class public final Lcom/ninja/engine/Oy;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,88:1\n55#1,12:89\n84#1,3:101\n55#1,12:104\n84#1,3:116\n55#1,12:119\n84#1,3:131\n*S KotlinDebug\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n30#1:89,12\n30#1:101,3\n39#1:104,12\n39#1:116,3\n48#1:119,12\n48#1:131,3\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,88:1\n55#1,12:89\n84#1,3:101\n55#1,12:104\n84#1,3:116\n55#1,12:119\n84#1,3:131\n*S KotlinDebug\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n30#1:89,12\n30#1:101,3\n39#1:104,12\n39#1:116,3\n48#1:119,12\n48#1:131,3\n*E\n"
.end annotation


# direct methods
.method public static final OooO00o(Landroid/widget/TextView;Lcom/ninja/engine/oo0OOOo;Lcom/ninja/engine/oo0OOOo;Lcom/ninja/engine/oo0OO00;)Landroid/text/TextWatcher;
    .locals 1
    .param p0    # Landroid/widget/TextView;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OOOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OOOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/TextView;",
            "Lcom/ninja/engine/oo0OOOo<",
            "-",
            "Ljava/lang/CharSequence;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oo0OOOo<",
            "-",
            "Ljava/lang/CharSequence;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Landroid/text/Editable;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Landroid/text/TextWatcher;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Oy$OooO0Oo;

    .line 2
    .line 3
    invoke-direct {v0, p3, p1, p2}, Lcom/ninja/engine/Oy$OooO0Oo;-><init>(Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OOOo;Lcom/ninja/engine/oo0OOOo;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static synthetic OooO0O0(Landroid/widget/TextView;Lcom/ninja/engine/oo0OOOo;Lcom/ninja/engine/oo0OOOo;Lcom/ninja/engine/oo0OO00;ILjava/lang/Object;)Landroid/text/TextWatcher;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/Oy$OooO00o;->OooOo00:Lcom/ninja/engine/Oy$OooO00o;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    sget-object p2, Lcom/ninja/engine/Oy$OooO0O0;->OooOo00:Lcom/ninja/engine/Oy$OooO0O0;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 14
    .line 15
    if-eqz p4, :cond_2

    .line 16
    .line 17
    sget-object p3, Lcom/ninja/engine/Oy$OooO0OO;->OooOo00:Lcom/ninja/engine/Oy$OooO0OO;

    .line 18
    .line 19
    :cond_2
    new-instance p4, Lcom/ninja/engine/Oy$OooO0Oo;

    .line 20
    .line 21
    invoke-direct {p4, p3, p1, p2}, Lcom/ninja/engine/Oy$OooO0Oo;-><init>(Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OOOo;Lcom/ninja/engine/oo0OOOo;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p4}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 25
    .line 26
    .line 27
    return-object p4
.end method

.method public static final OooO0OO(Landroid/widget/TextView;Lcom/ninja/engine/oo0OO00;)Landroid/text/TextWatcher;
    .locals 1
    .param p0    # Landroid/widget/TextView;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/TextView;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Landroid/text/Editable;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Landroid/text/TextWatcher;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Oy$OooO0o0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/Oy$OooO0o0;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static final OooO0Oo(Landroid/widget/TextView;Lcom/ninja/engine/oo0OOOo;)Landroid/text/TextWatcher;
    .locals 1
    .param p0    # Landroid/widget/TextView;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OOOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/TextView;",
            "Lcom/ninja/engine/oo0OOOo<",
            "-",
            "Ljava/lang/CharSequence;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Landroid/text/TextWatcher;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Oy$OooO0o;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/Oy$OooO0o;-><init>(Lcom/ninja/engine/oo0OOOo;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static final OooO0o0(Landroid/widget/TextView;Lcom/ninja/engine/oo0OOOo;)Landroid/text/TextWatcher;
    .locals 1
    .param p0    # Landroid/widget/TextView;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OOOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/TextView;",
            "Lcom/ninja/engine/oo0OOOo<",
            "-",
            "Ljava/lang/CharSequence;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Landroid/text/TextWatcher;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Oy$OooO0oO;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/Oy$OooO0oO;-><init>(Lcom/ninja/engine/oo0OOOo;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method
