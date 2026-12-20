.class public Landroidx/recyclerview/widget/OooOoo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/OooOoo$OooO0O0;,
        Landroidx/recyclerview/widget/OooOoo$OooO00o;,
        Landroidx/recyclerview/widget/OooOoo$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooO:I = 0x4

.field public static final OooO0OO:I = 0x1

.field public static final OooO0Oo:I = 0x2

.field public static final OooO0o:I = 0x0

.field public static final OooO0o0:I = 0x4

.field public static final OooO0oO:I = 0x1

.field public static final OooO0oo:I = 0x2

.field public static final OooOO0:I = 0x4

.field public static final OooOO0O:I = 0x10

.field public static final OooOO0o:I = 0x20

.field public static final OooOOO:I = 0x8

.field public static final OooOOO0:I = 0x40

.field public static final OooOOOO:I = 0x100

.field public static final OooOOOo:I = 0x200

.field public static final OooOOo:I = 0xc

.field public static final OooOOo0:I = 0x400

.field public static final OooOOoo:I = 0x1000

.field public static final OooOo0:I = 0x4000

.field public static final OooOo00:I = 0x2000

.field public static final OooOo0O:I = 0x7


# instance fields
.field public final OooO00o:Landroidx/recyclerview/widget/OooOoo$OooO0O0;

.field public OooO0O0:Landroidx/recyclerview/widget/OooOoo$OooO00o;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooOoo$OooO0O0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOoo;->OooO00o:Landroidx/recyclerview/widget/OooOoo$OooO0O0;

    new-instance p1, Landroidx/recyclerview/widget/OooOoo$OooO00o;

    invoke-direct {p1}, Landroidx/recyclerview/widget/OooOoo$OooO00o;-><init>()V

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOoo;->OooO0O0:Landroidx/recyclerview/widget/OooOoo$OooO00o;

    return-void
.end method


# virtual methods
.method public OooO00o(IIII)Landroid/view/View;
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoo;->OooO00o:Landroidx/recyclerview/widget/OooOoo$OooO0O0;

    invoke-interface {v0}, Landroidx/recyclerview/widget/OooOoo$OooO0O0;->OooO0OO()I

    move-result v0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOoo;->OooO00o:Landroidx/recyclerview/widget/OooOoo$OooO0O0;

    invoke-interface {v1}, Landroidx/recyclerview/widget/OooOoo$OooO0O0;->OooO0Oo()I

    move-result v1

    if-le p2, p1, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, -0x1

    :goto_0
    const/4 v3, 0x0

    :goto_1
    if-eq p1, p2, :cond_3

    iget-object v4, p0, Landroidx/recyclerview/widget/OooOoo;->OooO00o:Landroidx/recyclerview/widget/OooOoo$OooO0O0;

    invoke-interface {v4, p1}, Landroidx/recyclerview/widget/OooOoo$OooO0O0;->OooO00o(I)Landroid/view/View;

    move-result-object v4

    iget-object v5, p0, Landroidx/recyclerview/widget/OooOoo;->OooO00o:Landroidx/recyclerview/widget/OooOoo$OooO0O0;

    invoke-interface {v5, v4}, Landroidx/recyclerview/widget/OooOoo$OooO0O0;->OooO0O0(Landroid/view/View;)I

    move-result v5

    iget-object v6, p0, Landroidx/recyclerview/widget/OooOoo;->OooO00o:Landroidx/recyclerview/widget/OooOoo$OooO0O0;

    invoke-interface {v6, v4}, Landroidx/recyclerview/widget/OooOoo$OooO0O0;->OooO0o0(Landroid/view/View;)I

    move-result v6

    iget-object v7, p0, Landroidx/recyclerview/widget/OooOoo;->OooO0O0:Landroidx/recyclerview/widget/OooOoo$OooO00o;

    invoke-virtual {v7, v0, v1, v5, v6}, Landroidx/recyclerview/widget/OooOoo$OooO00o;->OooO0o0(IIII)V

    if-eqz p3, :cond_1

    iget-object v5, p0, Landroidx/recyclerview/widget/OooOoo;->OooO0O0:Landroidx/recyclerview/widget/OooOoo$OooO00o;

    invoke-virtual {v5}, Landroidx/recyclerview/widget/OooOoo$OooO00o;->OooO0Oo()V

    iget-object v5, p0, Landroidx/recyclerview/widget/OooOoo;->OooO0O0:Landroidx/recyclerview/widget/OooOoo$OooO00o;

    invoke-virtual {v5, p3}, Landroidx/recyclerview/widget/OooOoo$OooO00o;->OooO00o(I)V

    iget-object v5, p0, Landroidx/recyclerview/widget/OooOoo;->OooO0O0:Landroidx/recyclerview/widget/OooOoo$OooO00o;

    invoke-virtual {v5}, Landroidx/recyclerview/widget/OooOoo$OooO00o;->OooO0O0()Z

    move-result v5

    if-eqz v5, :cond_1

    return-object v4

    :cond_1
    if-eqz p4, :cond_2

    iget-object v5, p0, Landroidx/recyclerview/widget/OooOoo;->OooO0O0:Landroidx/recyclerview/widget/OooOoo$OooO00o;

    invoke-virtual {v5}, Landroidx/recyclerview/widget/OooOoo$OooO00o;->OooO0Oo()V

    iget-object v5, p0, Landroidx/recyclerview/widget/OooOoo;->OooO0O0:Landroidx/recyclerview/widget/OooOoo$OooO00o;

    invoke-virtual {v5, p4}, Landroidx/recyclerview/widget/OooOoo$OooO00o;->OooO00o(I)V

    iget-object v5, p0, Landroidx/recyclerview/widget/OooOoo;->OooO0O0:Landroidx/recyclerview/widget/OooOoo$OooO00o;

    invoke-virtual {v5}, Landroidx/recyclerview/widget/OooOoo$OooO00o;->OooO0O0()Z

    move-result v5

    if-eqz v5, :cond_2

    move-object v3, v4

    :cond_2
    add-int/2addr p1, v2

    goto :goto_1

    :cond_3
    return-object v3
.end method

.method public OooO0O0(Landroid/view/View;I)Z
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoo;->OooO0O0:Landroidx/recyclerview/widget/OooOoo$OooO00o;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOoo;->OooO00o:Landroidx/recyclerview/widget/OooOoo$OooO0O0;

    invoke-interface {v1}, Landroidx/recyclerview/widget/OooOoo$OooO0O0;->OooO0OO()I

    move-result v1

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOoo;->OooO00o:Landroidx/recyclerview/widget/OooOoo$OooO0O0;

    invoke-interface {v2}, Landroidx/recyclerview/widget/OooOoo$OooO0O0;->OooO0Oo()I

    move-result v2

    iget-object v3, p0, Landroidx/recyclerview/widget/OooOoo;->OooO00o:Landroidx/recyclerview/widget/OooOoo$OooO0O0;

    invoke-interface {v3, p1}, Landroidx/recyclerview/widget/OooOoo$OooO0O0;->OooO0O0(Landroid/view/View;)I

    move-result v3

    iget-object v4, p0, Landroidx/recyclerview/widget/OooOoo;->OooO00o:Landroidx/recyclerview/widget/OooOoo$OooO0O0;

    invoke-interface {v4, p1}, Landroidx/recyclerview/widget/OooOoo$OooO0O0;->OooO0o0(Landroid/view/View;)I

    move-result p1

    invoke-virtual {v0, v1, v2, v3, p1}, Landroidx/recyclerview/widget/OooOoo$OooO00o;->OooO0o0(IIII)V

    if-eqz p2, :cond_0

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOoo;->OooO0O0:Landroidx/recyclerview/widget/OooOoo$OooO00o;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOoo$OooO00o;->OooO0Oo()V

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOoo;->OooO0O0:Landroidx/recyclerview/widget/OooOoo$OooO00o;

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/OooOoo$OooO00o;->OooO00o(I)V

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOoo;->OooO0O0:Landroidx/recyclerview/widget/OooOoo$OooO00o;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOoo$OooO00o;->OooO0O0()Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
