.class public Lcom/ninja/engine/o00oOOO0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o00oOOO0$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO:Lcom/ninja/engine/gt;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/gt<",
            "Ljava/lang/String;",
            "Ljava/lang/reflect/Constructor<",
            "+",
            "Landroid/view/View;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final OooO0O0:[Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static final OooO0OO:[I

.field public static final OooO0Oo:[I

.field public static final OooO0o:[I

.field public static final OooO0o0:[I

.field public static final OooO0oO:[Ljava/lang/String;

.field public static final OooO0oo:Ljava/lang/String; = "AppCompatViewInflater"


# instance fields
.field public final OooO00o:[Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [Ljava/lang/Class;

    .line 3
    .line 4
    const-class v1, Landroid/content/Context;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    const-class v1, Landroid/util/AttributeSet;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sput-object v0, Lcom/ninja/engine/o00oOOO0;->OooO0O0:[Ljava/lang/Class;

    .line 15
    .line 16
    const v0, 0x101026f

    .line 17
    .line 18
    .line 19
    filled-new-array {v0}, [I

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lcom/ninja/engine/o00oOOO0;->OooO0OO:[I

    .line 24
    .line 25
    const v0, 0x1010580

    .line 26
    .line 27
    .line 28
    filled-new-array {v0}, [I

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Lcom/ninja/engine/o00oOOO0;->OooO0Oo:[I

    .line 33
    .line 34
    const v0, 0x101057c

    .line 35
    .line 36
    .line 37
    filled-new-array {v0}, [I

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/ninja/engine/o00oOOO0;->OooO0o0:[I

    .line 42
    .line 43
    const v0, 0x1010574

    .line 44
    .line 45
    .line 46
    filled-new-array {v0}, [I

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sput-object v0, Lcom/ninja/engine/o00oOOO0;->OooO0o:[I

    .line 51
    .line 52
    const-string v0, "android.view."

    .line 53
    .line 54
    const-string v1, "android.webkit."

    .line 55
    .line 56
    const-string v2, "android.widget."

    .line 57
    .line 58
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sput-object v0, Lcom/ninja/engine/o00oOOO0;->OooO0oO:[Ljava/lang/String;

    .line 63
    .line 64
    new-instance v0, Lcom/ninja/engine/gt;

    .line 65
    .line 66
    invoke-direct {v0}, Lcom/ninja/engine/gt;-><init>()V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/ninja/engine/o00oOOO0;->OooO:Lcom/ninja/engine/gt;

    .line 70
    .line 71
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    new-array v0, v0, [Ljava/lang/Object;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/ninja/engine/o00oOOO0;->OooO00o:[Ljava/lang/Object;

    .line 8
    .line 9
    return-void
.end method

.method public static OooOo0(Landroid/content/Context;Landroid/util/AttributeSet;ZZ)Landroid/content/Context;
    .locals 2

    .line 1
    sget-object v0, Lcom/ninja/engine/yj$OooOOO0;->o0O0O0oo:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, p1, v0, v1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    sget p2, Lcom/ninja/engine/yj$OooOOO0;->o0ooO:I

    .line 11
    .line 12
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p2, 0x0

    .line 18
    :goto_0
    if-eqz p3, :cond_1

    .line 19
    .line 20
    if-nez p2, :cond_1

    .line 21
    .line 22
    sget p2, Lcom/ninja/engine/yj$OooOOO0;->o0O0OOO0:I

    .line 23
    .line 24
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    :cond_1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 29
    .line 30
    .line 31
    if-eqz p2, :cond_3

    .line 32
    .line 33
    instance-of p1, p0, Lcom/ninja/engine/oOo00OOo;

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    move-object p1, p0

    .line 38
    check-cast p1, Lcom/ninja/engine/oOo00OOo;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00OOo;->OooO0OO()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eq p1, p2, :cond_3

    .line 45
    .line 46
    :cond_2
    new-instance p1, Lcom/ninja/engine/oOo00OOo;

    .line 47
    .line 48
    invoke-direct {p1, p0, p2}, Lcom/ninja/engine/oOo00OOo;-><init>(Landroid/content/Context;I)V

    .line 49
    .line 50
    .line 51
    move-object p0, p1

    .line 52
    :cond_3
    return-object p0
.end method


# virtual methods
.method public OooO(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00o0;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/o00o0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final OooO00o(Landroid/content/Context;Landroid/view/View;Landroid/util/AttributeSet;)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    sget-object v0, Lcom/ninja/engine/o00oOOO0;->OooO0Oo:[I

    .line 9
    .line 10
    invoke-virtual {p1, p3, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0, v1, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-static {p2, v2}, Lcom/ninja/engine/jG;->o000OOo0(Landroid/view/View;Z)V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 29
    .line 30
    .line 31
    sget-object v0, Lcom/ninja/engine/o00oOOO0;->OooO0o0:[I

    .line 32
    .line 33
    invoke-virtual {p1, p3, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-static {p2, v2}, Lcom/ninja/engine/jG;->o000Oo00(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 51
    .line 52
    .line 53
    sget-object v0, Lcom/ninja/engine/o00oOOO0;->OooO0o:[I

    .line 54
    .line 55
    invoke-virtual {p1, p3, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 60
    .line 61
    .line 62
    move-result p3

    .line 63
    if-eqz p3, :cond_3

    .line 64
    .line 65
    invoke-virtual {p1, v1, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 66
    .line 67
    .line 68
    move-result p3

    .line 69
    invoke-static {p2, p3}, Lcom/ninja/engine/jG;->o00O000(Landroid/view/View;Z)V

    .line 70
    .line 71
    .line 72
    :cond_3
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public final OooO0O0(Landroid/view/View;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/content/ContextWrapper;

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->hasOnClickListeners()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v1, Lcom/ninja/engine/o00oOOO0;->OooO0OO:[I

    .line 17
    .line 18
    invoke-virtual {v0, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    new-instance v1, Lcom/ninja/engine/o00oOOO0$OooO00o;

    .line 30
    .line 31
    invoke-direct {v1, p1, v0}, Lcom/ninja/engine/o00oOOO0$OooO00o;-><init>(Landroid/view/View;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 38
    .line 39
    .line 40
    :cond_2
    :goto_0
    return-void
.end method

.method public OooO0OO(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00OOOOo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00OOOOo;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/o00OOOOo;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooO0Oo(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00Oo000;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00Oo000;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/o00Oo000;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooO0o(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00Oo0oo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00Oo0oo;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/o00Oo0oo;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooO0o0(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00Oo0Oo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00Oo0Oo;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/o00Oo0Oo;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooO0oO(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/oo00oO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo00oO;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/oo00oO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooO0oo(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00o00o;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00o00o;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/o00o00o;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooOO0(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00o0OO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00o0OO0;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/o00o0OO0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooOO0O(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00o0OoO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00o0OoO;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/o00o0OoO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooOO0o(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00o0Ooo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00o0Ooo;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/o00o0Ooo;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooOOO(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatSpinner;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroidx/appcompat/widget/AppCompatSpinner;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/appcompat/widget/AppCompatSpinner;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooOOO0(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00o0o0o;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00o0o0o;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/o00o0o0o;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooOOOO(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00oO000;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00oO000;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/o00oO000;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooOOOo(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00oOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00oOO;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/o00oOO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final OooOOo(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;ZZZZ)Landroid/view/View;
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    if-eqz p5, :cond_0

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object p1, p3

    .line 11
    :goto_0
    if-nez p6, :cond_1

    .line 12
    .line 13
    if-eqz p7, :cond_2

    .line 14
    .line 15
    :cond_1
    invoke-static {p1, p4, p6, p7}, Lcom/ninja/engine/o00oOOO0;->OooOo0(Landroid/content/Context;Landroid/util/AttributeSet;ZZ)Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :cond_2
    if-eqz p8, :cond_3

    .line 20
    .line 21
    invoke-static {p1}, Lcom/ninja/engine/Pz;->OooO0O0(Landroid/content/Context;)Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    :cond_3
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 29
    .line 30
    .line 31
    move-result p5

    .line 32
    const/4 p6, -0x1

    .line 33
    sparse-switch p5, :sswitch_data_0

    .line 34
    .line 35
    .line 36
    goto/16 :goto_1

    .line 37
    .line 38
    :sswitch_0
    const-string p5, "Button"

    .line 39
    .line 40
    invoke-virtual {p2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p5

    .line 44
    if-nez p5, :cond_4

    .line 45
    .line 46
    goto/16 :goto_1

    .line 47
    .line 48
    :cond_4
    const/16 p6, 0xd

    .line 49
    .line 50
    goto/16 :goto_1

    .line 51
    .line 52
    :sswitch_1
    const-string p5, "EditText"

    .line 53
    .line 54
    invoke-virtual {p2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p5

    .line 58
    if-nez p5, :cond_5

    .line 59
    .line 60
    goto/16 :goto_1

    .line 61
    .line 62
    :cond_5
    const/16 p6, 0xc

    .line 63
    .line 64
    goto/16 :goto_1

    .line 65
    .line 66
    :sswitch_2
    const-string p5, "CheckBox"

    .line 67
    .line 68
    invoke-virtual {p2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result p5

    .line 72
    if-nez p5, :cond_6

    .line 73
    .line 74
    goto/16 :goto_1

    .line 75
    .line 76
    :cond_6
    const/16 p6, 0xb

    .line 77
    .line 78
    goto/16 :goto_1

    .line 79
    .line 80
    :sswitch_3
    const-string p5, "AutoCompleteTextView"

    .line 81
    .line 82
    invoke-virtual {p2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p5

    .line 86
    if-nez p5, :cond_7

    .line 87
    .line 88
    goto/16 :goto_1

    .line 89
    .line 90
    :cond_7
    const/16 p6, 0xa

    .line 91
    .line 92
    goto/16 :goto_1

    .line 93
    .line 94
    :sswitch_4
    const-string p5, "ImageView"

    .line 95
    .line 96
    invoke-virtual {p2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p5

    .line 100
    if-nez p5, :cond_8

    .line 101
    .line 102
    goto/16 :goto_1

    .line 103
    .line 104
    :cond_8
    const/16 p6, 0x9

    .line 105
    .line 106
    goto/16 :goto_1

    .line 107
    .line 108
    :sswitch_5
    const-string p5, "ToggleButton"

    .line 109
    .line 110
    invoke-virtual {p2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result p5

    .line 114
    if-nez p5, :cond_9

    .line 115
    .line 116
    goto/16 :goto_1

    .line 117
    .line 118
    :cond_9
    const/16 p6, 0x8

    .line 119
    .line 120
    goto/16 :goto_1

    .line 121
    .line 122
    :sswitch_6
    const-string p5, "RadioButton"

    .line 123
    .line 124
    invoke-virtual {p2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result p5

    .line 128
    if-nez p5, :cond_a

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_a
    const/4 p6, 0x7

    .line 132
    goto :goto_1

    .line 133
    :sswitch_7
    const-string p5, "Spinner"

    .line 134
    .line 135
    invoke-virtual {p2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result p5

    .line 139
    if-nez p5, :cond_b

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_b
    const/4 p6, 0x6

    .line 143
    goto :goto_1

    .line 144
    :sswitch_8
    const-string p5, "SeekBar"

    .line 145
    .line 146
    invoke-virtual {p2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result p5

    .line 150
    if-nez p5, :cond_c

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_c
    const/4 p6, 0x5

    .line 154
    goto :goto_1

    .line 155
    :sswitch_9
    const-string p5, "ImageButton"

    .line 156
    .line 157
    invoke-virtual {p2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result p5

    .line 161
    if-nez p5, :cond_d

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_d
    const/4 p6, 0x4

    .line 165
    goto :goto_1

    .line 166
    :sswitch_a
    const-string p5, "TextView"

    .line 167
    .line 168
    invoke-virtual {p2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result p5

    .line 172
    if-nez p5, :cond_e

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_e
    const/4 p6, 0x3

    .line 176
    goto :goto_1

    .line 177
    :sswitch_b
    const-string p5, "MultiAutoCompleteTextView"

    .line 178
    .line 179
    invoke-virtual {p2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result p5

    .line 183
    if-nez p5, :cond_f

    .line 184
    .line 185
    goto :goto_1

    .line 186
    :cond_f
    const/4 p6, 0x2

    .line 187
    goto :goto_1

    .line 188
    :sswitch_c
    const-string p5, "CheckedTextView"

    .line 189
    .line 190
    invoke-virtual {p2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result p5

    .line 194
    if-nez p5, :cond_10

    .line 195
    .line 196
    goto :goto_1

    .line 197
    :cond_10
    const/4 p6, 0x1

    .line 198
    goto :goto_1

    .line 199
    :sswitch_d
    const-string p5, "RatingBar"

    .line 200
    .line 201
    invoke-virtual {p2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result p5

    .line 205
    if-nez p5, :cond_11

    .line 206
    .line 207
    goto :goto_1

    .line 208
    :cond_11
    const/4 p6, 0x0

    .line 209
    :goto_1
    packed-switch p6, :pswitch_data_0

    .line 210
    .line 211
    .line 212
    invoke-virtual {p0, p1, p2, p4}, Lcom/ninja/engine/o00oOOO0;->OooOOo0(Landroid/content/Context;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/View;

    .line 213
    .line 214
    .line 215
    move-result-object p5

    .line 216
    goto :goto_3

    .line 217
    :pswitch_0
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/o00oOOO0;->OooO0Oo(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00Oo000;

    .line 218
    .line 219
    .line 220
    move-result-object p5

    .line 221
    :goto_2
    invoke-virtual {p0, p5, p2}, Lcom/ninja/engine/o00oOOO0;->OooOo0O(Landroid/view/View;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    goto :goto_3

    .line 225
    :pswitch_1
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/o00oOOO0;->OooO0oO(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/oo00oO;

    .line 226
    .line 227
    .line 228
    move-result-object p5

    .line 229
    goto :goto_2

    .line 230
    :pswitch_2
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/o00oOOO0;->OooO0o0(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00Oo0Oo;

    .line 231
    .line 232
    .line 233
    move-result-object p5

    .line 234
    goto :goto_2

    .line 235
    :pswitch_3
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/o00oOOO0;->OooO0OO(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00OOOOo;

    .line 236
    .line 237
    .line 238
    move-result-object p5

    .line 239
    goto :goto_2

    .line 240
    :pswitch_4
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/o00oOOO0;->OooO(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00o0;

    .line 241
    .line 242
    .line 243
    move-result-object p5

    .line 244
    goto :goto_2

    .line 245
    :pswitch_5
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/o00oOOO0;->OooOOOo(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00oOO;

    .line 246
    .line 247
    .line 248
    move-result-object p5

    .line 249
    goto :goto_2

    .line 250
    :pswitch_6
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/o00oOOO0;->OooOO0O(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00o0OoO;

    .line 251
    .line 252
    .line 253
    move-result-object p5

    .line 254
    goto :goto_2

    .line 255
    :pswitch_7
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/o00oOOO0;->OooOOO(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatSpinner;

    .line 256
    .line 257
    .line 258
    move-result-object p5

    .line 259
    goto :goto_2

    .line 260
    :pswitch_8
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/o00oOOO0;->OooOOO0(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00o0o0o;

    .line 261
    .line 262
    .line 263
    move-result-object p5

    .line 264
    goto :goto_2

    .line 265
    :pswitch_9
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/o00oOOO0;->OooO0oo(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00o00o;

    .line 266
    .line 267
    .line 268
    move-result-object p5

    .line 269
    goto :goto_2

    .line 270
    :pswitch_a
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/o00oOOO0;->OooOOOO(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00oO000;

    .line 271
    .line 272
    .line 273
    move-result-object p5

    .line 274
    goto :goto_2

    .line 275
    :pswitch_b
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/o00oOOO0;->OooOO0(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00o0OO0;

    .line 276
    .line 277
    .line 278
    move-result-object p5

    .line 279
    goto :goto_2

    .line 280
    :pswitch_c
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/o00oOOO0;->OooO0o(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00Oo0oo;

    .line 281
    .line 282
    .line 283
    move-result-object p5

    .line 284
    goto :goto_2

    .line 285
    :pswitch_d
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/o00oOOO0;->OooOO0o(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o00o0Ooo;

    .line 286
    .line 287
    .line 288
    move-result-object p5

    .line 289
    goto :goto_2

    .line 290
    :goto_3
    if-nez p5, :cond_12

    .line 291
    .line 292
    if-eq p3, p1, :cond_12

    .line 293
    .line 294
    invoke-virtual {p0, p1, p2, p4}, Lcom/ninja/engine/o00oOOO0;->OooOo00(Landroid/content/Context;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/View;

    .line 295
    .line 296
    .line 297
    move-result-object p5

    .line 298
    :cond_12
    if-eqz p5, :cond_13

    .line 299
    .line 300
    invoke-virtual {p0, p5, p4}, Lcom/ninja/engine/o00oOOO0;->OooO0O0(Landroid/view/View;Landroid/util/AttributeSet;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {p0, p1, p5, p4}, Lcom/ninja/engine/o00oOOO0;->OooO00o(Landroid/content/Context;Landroid/view/View;Landroid/util/AttributeSet;)V

    .line 304
    .line 305
    .line 306
    :cond_13
    return-object p5

    .line 307
    :sswitch_data_0
    .sparse-switch
        -0x7404ceea -> :sswitch_d
        -0x56c015e7 -> :sswitch_c
        -0x503aa7ad -> :sswitch_b
        -0x37f7066e -> :sswitch_a
        -0x37e04bb3 -> :sswitch_9
        -0x274065a5 -> :sswitch_8
        -0x1440b607 -> :sswitch_7
        0x2e46a6ed -> :sswitch_6
        0x2fa453c6 -> :sswitch_5
        0x431b5280 -> :sswitch_4
        0x5445f9ba -> :sswitch_3
        0x5f7507c3 -> :sswitch_2
        0x63577677 -> :sswitch_1
        0x77471352 -> :sswitch_0
    .end sparse-switch

    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public OooOOo0(Landroid/content/Context;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 0
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final OooOOoo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;,
            Landroid/view/InflateException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/o00oOOO0;->OooO:Lcom/ninja/engine/gt;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Lcom/ninja/engine/gt;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/reflect/Constructor;

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object p3, p2

    .line 30
    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-static {p3, v1, p1}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-class p3, Landroid/view/View;

    .line 40
    .line 41
    invoke-virtual {p1, p3}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    sget-object p3, Lcom/ninja/engine/o00oOOO0;->OooO0O0:[Ljava/lang/Class;

    .line 46
    .line 47
    invoke-virtual {p1, p3}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, p2, v1}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    :cond_1
    const/4 p1, 0x1

    .line 55
    invoke-virtual {v1, p1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/ninja/engine/o00oOOO0;->OooO00o:[Ljava/lang/Object;

    .line 59
    .line 60
    invoke-virtual {v1, p1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Landroid/view/View;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    .line 66
    return-object p1

    .line 67
    :catch_0
    const/4 p1, 0x0

    .line 68
    return-object p1
.end method

.method public final OooOo00(Landroid/content/Context;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 5

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const-string p2, "class"

    .line 11
    .line 12
    invoke-interface {p3, v1, p2}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    :cond_0
    const/4 v0, 0x1

    .line 17
    const/4 v2, 0x0

    .line 18
    :try_start_0
    iget-object v3, p0, Lcom/ninja/engine/o00oOOO0;->OooO00o:[Ljava/lang/Object;

    .line 19
    .line 20
    aput-object p1, v3, v2

    .line 21
    .line 22
    aput-object p3, v3, v0

    .line 23
    .line 24
    const/16 p3, 0x2e

    .line 25
    .line 26
    invoke-virtual {p2, p3}, Ljava/lang/String;->indexOf(I)I

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    const/4 v3, -0x1

    .line 31
    if-ne v3, p3, :cond_3

    .line 32
    .line 33
    const/4 p3, 0x0

    .line 34
    :goto_0
    sget-object v3, Lcom/ninja/engine/o00oOOO0;->OooO0oO:[Ljava/lang/String;

    .line 35
    .line 36
    array-length v4, v3

    .line 37
    if-ge p3, v4, :cond_2

    .line 38
    .line 39
    aget-object v3, v3, p3

    .line 40
    .line 41
    invoke-virtual {p0, p1, p2, v3}, Lcom/ninja/engine/o00oOOO0;->OooOOoo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    iget-object p1, p0, Lcom/ninja/engine/o00oOOO0;->OooO00o:[Ljava/lang/Object;

    .line 48
    .line 49
    aput-object v1, p1, v2

    .line 50
    .line 51
    aput-object v1, p1, v0

    .line 52
    .line 53
    return-object v3

    .line 54
    :cond_1
    add-int/lit8 p3, p3, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/o00oOOO0;->OooO00o:[Ljava/lang/Object;

    .line 60
    .line 61
    aput-object v1, p1, v2

    .line 62
    .line 63
    aput-object v1, p1, v0

    .line 64
    .line 65
    return-object v1

    .line 66
    :cond_3
    :try_start_1
    invoke-virtual {p0, p1, p2, v1}, Lcom/ninja/engine/o00oOOO0;->OooOOoo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    iget-object p2, p0, Lcom/ninja/engine/o00oOOO0;->OooO00o:[Ljava/lang/Object;

    .line 71
    .line 72
    aput-object v1, p2, v2

    .line 73
    .line 74
    aput-object v1, p2, v0

    .line 75
    .line 76
    return-object p1

    .line 77
    :goto_1
    iget-object p2, p0, Lcom/ninja/engine/o00oOOO0;->OooO00o:[Ljava/lang/Object;

    .line 78
    .line 79
    aput-object v1, p2, v2

    .line 80
    .line 81
    aput-object v1, p2, v0

    .line 82
    .line 83
    throw p1

    .line 84
    :catch_0
    iget-object p1, p0, Lcom/ninja/engine/o00oOOO0;->OooO00o:[Ljava/lang/Object;

    .line 85
    .line 86
    aput-object v1, p1, v2

    .line 87
    .line 88
    aput-object v1, p1, v0

    .line 89
    .line 90
    return-object v1
.end method

.method public final OooOo0O(Landroid/view/View;Ljava/lang/String;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, " asked to inflate view for <"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p2, ">, but returned null"

    .line 31
    .line 32
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p1
.end method
