.class public Lcom/ninja/engine/o00O0o0o;
.super Lcom/ninja/engine/LF;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0O0ooO;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o00O0o0o$OooO0OO;,
        Lcom/ninja/engine/o00O0o0o$OooO0Oo;
    }
.end annotation


# static fields
.field public static final OooOoOO:Ljava/lang/String; = "AnimatedVDCompat"

.field public static final OooOoo:Ljava/lang/String; = "target"

.field public static final OooOoo0:Ljava/lang/String; = "animated-vector"

.field public static final OooOooO:Z = false


# instance fields
.field public OooOo:Landroid/animation/Animator$AnimatorListener;

.field public OooOo0:Landroid/content/Context;

.field public OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

.field public OooOo0O:Landroid/animation/ArgbEvaluator;

.field public OooOo0o:Lcom/ninja/engine/o00O0o0o$OooO0Oo;

.field public final OooOoO:Landroid/graphics/drawable/Drawable$Callback;

.field public OooOoO0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/o0O0ooO$OooO00o;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0, v0, v0}, Lcom/ninja/engine/o00O0o0o;-><init>(Landroid/content/Context;Lcom/ninja/engine/o00O0o0o$OooO0OO;Landroid/content/res/Resources;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0, v0}, Lcom/ninja/engine/o00O0o0o;-><init>(Landroid/content/Context;Lcom/ninja/engine/o00O0o0o$OooO0OO;Landroid/content/res/Resources;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/ninja/engine/o00O0o0o$OooO0OO;Landroid/content/res/Resources;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o00O0o0o$OooO0OO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/content/res/Resources;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/LF;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo0O:Landroid/animation/ArgbEvaluator;

    iput-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo:Landroid/animation/Animator$AnimatorListener;

    iput-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOoO0:Ljava/util/ArrayList;

    new-instance v0, Lcom/ninja/engine/o00O0o0o$OooO00o;

    invoke-direct {v0, p0}, Lcom/ninja/engine/o00O0o0o$OooO00o;-><init>(Lcom/ninja/engine/o00O0o0o;)V

    iput-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOoO:Landroid/graphics/drawable/Drawable$Callback;

    iput-object p1, p0, Lcom/ninja/engine/o00O0o0o;->OooOo0:Landroid/content/Context;

    if-eqz p2, :cond_0

    iput-object p2, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    goto :goto_0

    :cond_0
    new-instance v1, Lcom/ninja/engine/o00O0o0o$OooO0OO;

    invoke-direct {v1, p1, p2, v0, p3}, Lcom/ninja/engine/o00O0o0o$OooO0OO;-><init>(Landroid/content/Context;Lcom/ninja/engine/o00O0o0o$OooO0OO;Landroid/graphics/drawable/Drawable$Callback;Landroid/content/res/Resources;)V

    iput-object v1, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    :goto_0
    return-void
.end method

.method public static OooO00o(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    instance-of v0, p0, Landroid/graphics/drawable/Animatable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v1, 0x18

    .line 9
    .line 10
    if-lt v0, v1, :cond_1

    .line 11
    .line 12
    check-cast p0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 13
    .line 14
    invoke-static {p0}, Lcom/ninja/engine/o00O0o0;->OooO00o(Landroid/graphics/drawable/AnimatedVectorDrawable;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    check-cast p0, Lcom/ninja/engine/o00O0o0o;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/ninja/engine/o00O0o0o;->OooO0OO()V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public static OooO0o(Landroid/content/Context;Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Lcom/ninja/engine/o00O0o0o;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00O0o0o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/o00O0o0o;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/ninja/engine/o00O0o0o;->inflate(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static OooO0o0(Landroid/content/Context;I)Lcom/ninja/engine/o00O0o0o;
    .locals 4
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/ninja/engine/o00O0o0o;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/ninja/engine/o00O0o0o;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {v1, p1, p0}, Lcom/ninja/engine/Lm;->OooO0oO(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    iput-object p0, v0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 25
    .line 26
    iget-object p1, v0, Lcom/ninja/engine/o00O0o0o;->OooOoO:Landroid/graphics/drawable/Drawable$Callback;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 29
    .line 30
    .line 31
    new-instance p0, Lcom/ninja/engine/o00O0o0o$OooO0Oo;

    .line 32
    .line 33
    iget-object p1, v0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-direct {p0, p1}, Lcom/ninja/engine/o00O0o0o$OooO0Oo;-><init>(Landroid/graphics/drawable/Drawable$ConstantState;)V

    .line 40
    .line 41
    .line 42
    iput-object p0, v0, Lcom/ninja/engine/o00O0o0o;->OooOo0o:Lcom/ninja/engine/o00O0o0o$OooO0Oo;

    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :try_start_0
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {p1}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    :goto_0
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    const/4 v2, 0x2

    .line 62
    if-eq v1, v2, :cond_1

    .line 63
    .line 64
    const/4 v3, 0x1

    .line 65
    if-eq v1, v3, :cond_1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    if-ne v1, v2, :cond_2

    .line 69
    .line 70
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-static {p0, v1, p1, v0, v2}, Lcom/ninja/engine/o00O0o0o;->OooO0o(Landroid/content/Context;Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Lcom/ninja/engine/o00O0o0o;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0

    .line 83
    :cond_2
    new-instance p0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 84
    .line 85
    const-string p1, "No start tag found"

    .line 86
    .line 87
    invoke-direct {p0, p1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p0
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    :catch_0
    const/4 p0, 0x0

    .line 92
    return-object p0
.end method

.method public static OooO0oO(Landroid/graphics/drawable/Drawable;Lcom/ninja/engine/o0O0ooO$OooO00o;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    instance-of v0, p0, Landroid/graphics/drawable/Animatable;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/16 v1, 0x18

    .line 14
    .line 15
    if-lt v0, v1, :cond_2

    .line 16
    .line 17
    check-cast p0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 18
    .line 19
    invoke-static {p0, p1}, Lcom/ninja/engine/o00O0o0o;->OooO0oo(Landroid/graphics/drawable/AnimatedVectorDrawable;Lcom/ninja/engine/o0O0ooO$OooO00o;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_2
    check-cast p0, Lcom/ninja/engine/o00O0o0o;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o00O0o0o;->OooO0Oo(Lcom/ninja/engine/o0O0ooO$OooO00o;)V

    .line 26
    .line 27
    .line 28
    :cond_3
    :goto_0
    return-void
.end method

.method public static OooO0oo(Landroid/graphics/drawable/AnimatedVectorDrawable;Lcom/ninja/engine/o0O0ooO$OooO00o;)V
    .locals 0
    .param p0    # Landroid/graphics/drawable/AnimatedVectorDrawable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/o0O0ooO$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/o0O0ooO$OooO00o;->OooO00o()Landroid/graphics/drawable/Animatable2$AnimationCallback;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, Lcom/ninja/engine/o00oOOo;->OooO00o(Landroid/graphics/drawable/AnimatedVectorDrawable;Landroid/graphics/drawable/Animatable2$AnimationCallback;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static OooOO0o(Landroid/graphics/drawable/Drawable;Lcom/ninja/engine/o0O0ooO$OooO00o;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_3

    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    instance-of v1, p0, Landroid/graphics/drawable/Animatable;

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    return v0

    .line 12
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    .line 14
    const/16 v1, 0x18

    .line 15
    .line 16
    if-lt v0, v1, :cond_2

    .line 17
    .line 18
    check-cast p0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 19
    .line 20
    invoke-static {p0, p1}, Lcom/ninja/engine/o00O0o0o;->OooOOO0(Landroid/graphics/drawable/AnimatedVectorDrawable;Lcom/ninja/engine/o0O0ooO$OooO00o;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_2
    check-cast p0, Lcom/ninja/engine/o00O0o0o;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o00O0o0o;->OooO0O0(Lcom/ninja/engine/o0O0ooO$OooO00o;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    return p0

    .line 32
    :cond_3
    :goto_0
    return v0
.end method

.method public static OooOOO0(Landroid/graphics/drawable/AnimatedVectorDrawable;Lcom/ninja/engine/o0O0ooO$OooO00o;)Z
    .locals 0
    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/o0O0ooO$OooO00o;->OooO00o()Landroid/graphics/drawable/Animatable2$AnimationCallback;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, Lcom/ninja/engine/o00O0o0O;->OooO00o(Landroid/graphics/drawable/AnimatedVectorDrawable;Landroid/graphics/drawable/Animatable2$AnimationCallback;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method


# virtual methods
.method public final OooO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo:Landroid/animation/Animator$AnimatorListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0OO:Landroid/animation/AnimatorSet;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Landroid/animation/Animator;->removeListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo:Landroid/animation/Animator$AnimatorListener;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/o0O0ooO$OooO00o;)Z
    .locals 1
    .param p1    # Lcom/ninja/engine/o0O0ooO$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast v0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 6
    .line 7
    invoke-static {v0, p1}, Lcom/ninja/engine/o00O0o0o;->OooOOO0(Landroid/graphics/drawable/AnimatedVectorDrawable;Lcom/ninja/engine/o0O0ooO$OooO00o;)Z

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOoO0:Ljava/util/ArrayList;

    .line 11
    .line 12
    if-eqz v0, :cond_3

    .line 13
    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOoO0:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/ninja/engine/o00O0o0o;->OooO()V

    .line 30
    .line 31
    .line 32
    :cond_2
    return p1

    .line 33
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method public OooO0OO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast v0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/ninja/engine/o00O0o0;->OooO00o(Landroid/graphics/drawable/AnimatedVectorDrawable;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o00O0o0o;->OooO()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOoO0:Ljava/util/ArrayList;

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public OooO0Oo(Lcom/ninja/engine/o0O0ooO$OooO00o;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0O0ooO$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast v0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 6
    .line 7
    invoke-static {v0, p1}, Lcom/ninja/engine/o00O0o0o;->OooO0oo(Landroid/graphics/drawable/AnimatedVectorDrawable;Lcom/ninja/engine/o0O0ooO$OooO00o;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    if-nez p1, :cond_1

    .line 12
    .line 13
    return-void

    .line 14
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOoO0:Ljava/util/ArrayList;

    .line 15
    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOoO0:Ljava/util/ArrayList;

    .line 24
    .line 25
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOoO0:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    return-void

    .line 34
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOoO0:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/ninja/engine/o00O0o0o;->OooOo:Landroid/animation/Animator$AnimatorListener;

    .line 40
    .line 41
    if-nez p1, :cond_4

    .line 42
    .line 43
    new-instance p1, Lcom/ninja/engine/o00O0o0o$OooO0O0;

    .line 44
    .line 45
    invoke-direct {p1, p0}, Lcom/ninja/engine/o00O0o0o$OooO0O0;-><init>(Lcom/ninja/engine/o00O0o0o;)V

    .line 46
    .line 47
    .line 48
    iput-object p1, p0, Lcom/ninja/engine/o00O0o0o;->OooOo:Landroid/animation/Animator$AnimatorListener;

    .line 49
    .line 50
    :cond_4
    iget-object p1, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 51
    .line 52
    iget-object p1, p1, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0OO:Landroid/animation/AnimatorSet;

    .line 53
    .line 54
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo:Landroid/animation/Animator$AnimatorListener;

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final OooOO0(Ljava/lang/String;Landroid/animation/Animator;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/MF;->OooO0oo(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p2, v0}, Landroid/animation/Animator;->setTarget(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 13
    .line 14
    iget-object v1, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0Oo:Ljava/util/ArrayList;

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    new-instance v1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v1, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0Oo:Ljava/util/ArrayList;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 26
    .line 27
    new-instance v1, Lcom/ninja/engine/o00ooo0o;

    .line 28
    .line 29
    invoke-direct {v1}, Lcom/ninja/engine/o00ooo0o;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v1, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0o0:Lcom/ninja/engine/o00ooo0o;

    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0Oo:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 42
    .line 43
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0o0:Lcom/ninja/engine/o00ooo0o;

    .line 44
    .line 45
    invoke-virtual {v0, p2, p1}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final OooOO0O(Landroid/animation/Animator;)V
    .locals 3

    .line 1
    instance-of v0, p1, Landroid/animation/AnimatorSet;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroid/animation/AnimatorSet;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->getChildAnimations()Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-ge v1, v2, :cond_0

    .line 20
    .line 21
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Landroid/animation/Animator;

    .line 26
    .line 27
    invoke-virtual {p0, v2}, Lcom/ninja/engine/o00O0o0o;->OooOO0O(Landroid/animation/Animator;)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    instance-of v0, p1, Landroid/animation/ObjectAnimator;

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    check-cast p1, Landroid/animation/ObjectAnimator;

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/animation/ObjectAnimator;->getPropertyName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v1, "fillColor"

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_1

    .line 50
    .line 51
    const-string v1, "strokeColor"

    .line 52
    .line 53
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo0O:Landroid/animation/ArgbEvaluator;

    .line 60
    .line 61
    if-nez v0, :cond_2

    .line 62
    .line 63
    new-instance v0, Landroid/animation/ArgbEvaluator;

    .line 64
    .line 65
    invoke-direct {v0}, Landroid/animation/ArgbEvaluator;-><init>()V

    .line 66
    .line 67
    .line 68
    iput-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo0O:Landroid/animation/ArgbEvaluator;

    .line 69
    .line 70
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo0O:Landroid/animation/ArgbEvaluator;

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->setEvaluator(Landroid/animation/TypeEvaluator;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    return-void
.end method

.method public applyTheme(Landroid/content/res/Resources$Theme;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/oOOOOoO;->OooO00o(Landroid/graphics/drawable/Drawable;Landroid/content/res/Resources$Theme;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public canApplyTheme()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/oOOOOoO;->OooO0O0(Landroid/graphics/drawable/Drawable;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public bridge synthetic clearColorFilter()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/LF;->clearColorFilter()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/ninja/engine/MF;->draw(Landroid/graphics/Canvas;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 17
    .line 18
    iget-object p1, p1, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0OO:Landroid/animation/AnimatorSet;

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->isStarted()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public getAlpha()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/oOOOOoO;->OooO0Oo(Landroid/graphics/drawable/Drawable;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/MF;->getAlpha()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public getChangingConfigurations()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getChangingConfigurations()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->getChangingConfigurations()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget-object v1, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 15
    .line 16
    iget v1, v1, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO00o:I

    .line 17
    .line 18
    or-int/2addr v0, v1

    .line 19
    return v0
.end method

.method public getColorFilter()Landroid/graphics/ColorFilter;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/oOOOOoO;->OooO0o0(Landroid/graphics/drawable/Drawable;)Landroid/graphics/ColorFilter;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/MF;->getColorFilter()Landroid/graphics/ColorFilter;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v1, 0x18

    .line 8
    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/o00O0o0o$OooO0Oo;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, Lcom/ninja/engine/o00O0o0o$OooO0Oo;-><init>(Landroid/graphics/drawable/Drawable$ConstantState;)V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return-object v0
.end method

.method public bridge synthetic getCurrent()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/LF;->getCurrent()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getIntrinsicHeight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/MF;->getIntrinsicHeight()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public getIntrinsicWidth()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/MF;->getIntrinsicWidth()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public bridge synthetic getMinimumHeight()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/LF;->getMinimumHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getMinimumWidth()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/LF;->getMinimumWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getOpacity()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getOpacity()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/MF;->getOpacity()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public bridge synthetic getPadding(Landroid/graphics/Rect;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/LF;->getPadding(Landroid/graphics/Rect;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic getState()[I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/LF;->getState()[I

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic getTransparentRegion()Landroid/graphics/Region;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/LF;->getTransparentRegion()Landroid/graphics/Region;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public inflate(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/ninja/engine/o00O0o0o;->inflate(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V

    return-void
.end method

.method public inflate(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_0

    invoke-static {v0, p1, p2, p3, p4}, Lcom/ninja/engine/oOOOOoO;->OooO0oO(Landroid/graphics/drawable/Drawable;Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V

    return-void

    :cond_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    move-result v0

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    move-result v1

    const/4 v2, 0x1

    add-int/2addr v1, v2

    :goto_0
    if-eq v0, v2, :cond_7

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    move-result v3

    if-ge v3, v1, :cond_1

    const/4 v3, 0x3

    if-eq v0, v3, :cond_7

    :cond_1
    const/4 v3, 0x2

    if-ne v0, v3, :cond_6

    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v3, "animated-vector"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_4

    sget-object v0, Lcom/ninja/engine/o000ooo;->Oooo0o:[I

    invoke-static {p1, p4, p3, v0}, Lcom/ninja/engine/gC;->OooOOoo(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v0

    invoke-virtual {v0, v4, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    if-eqz v3, :cond_3

    invoke-static {p1, v3, p4}, Lcom/ninja/engine/MF;->OooO0o0(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Lcom/ninja/engine/MF;

    move-result-object v3

    invoke-virtual {v3, v4}, Lcom/ninja/engine/MF;->OooOOO0(Z)V

    iget-object v4, p0, Lcom/ninja/engine/o00O0o0o;->OooOoO:Landroid/graphics/drawable/Drawable$Callback;

    invoke-virtual {v3, v4}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    iget-object v4, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    iget-object v4, v4, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    if-eqz v4, :cond_2

    const/4 v5, 0x0

    invoke-virtual {v4, v5}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    :cond_2
    iget-object v4, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    iput-object v3, v4, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    :cond_3
    :goto_1
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    goto :goto_2

    :cond_4
    const-string v3, "target"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    sget-object v0, Lcom/ninja/engine/o000ooo;->Oooo0oo:[I

    invoke-virtual {p1, p3, v0}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v4

    if-eqz v4, :cond_3

    iget-object v5, p0, Lcom/ninja/engine/o00O0o0o;->OooOo0:Landroid/content/Context;

    if-eqz v5, :cond_5

    invoke-static {v5, v4}, Lcom/ninja/engine/o00O0ooo;->OooOO0(Landroid/content/Context;I)Landroid/animation/Animator;

    move-result-object v4

    invoke-virtual {p0, v3, v4}, Lcom/ninja/engine/o00O0o0o;->OooOO0(Ljava/lang/String;Landroid/animation/Animator;)V

    goto :goto_1

    :cond_5
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Context can\'t be null when inflating animators"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    :goto_2
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v0

    goto :goto_0

    :cond_7
    iget-object p1, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    invoke-virtual {p1}, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO00o()V

    return-void
.end method

.method public isAutoMirrored()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/oOOOOoO;->OooO0oo(Landroid/graphics/drawable/Drawable;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/MF;->isAutoMirrored()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public isRunning()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast v0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/graphics/drawable/AnimatedVectorDrawable;->isRunning()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0OO:Landroid/animation/AnimatorSet;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->isRunning()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    return v0
.end method

.method public isStateful()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/MF;->isStateful()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public bridge synthetic jumpToCurrentState()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/LF;->jumpToCurrentState()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public mutate()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    :cond_0
    return-object p0
.end method

.method public onBoundsChange(Landroid/graphics/Rect;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onLevelChange(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public onStateChange([I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/ninja/engine/MF;->setState([I)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public setAlpha(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/ninja/engine/MF;->setAlpha(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setAutoMirrored(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/oOOOOoO;->OooOO0(Landroid/graphics/drawable/Drawable;Z)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/ninja/engine/MF;->setAutoMirrored(Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public bridge synthetic setChangingConfigurations(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/LF;->setChangingConfigurations(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/LF;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/MF;->setColorFilter(Landroid/graphics/ColorFilter;)V

    return-void
.end method

.method public bridge synthetic setFilterBitmap(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/LF;->setFilterBitmap(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setHotspot(FF)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/LF;->setHotspot(FF)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setHotspotBounds(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/ninja/engine/LF;->setHotspotBounds(IIII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setState([I)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/LF;->setState([I)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public setTint(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/oOOOOoO;->OooOOO(Landroid/graphics/drawable/Drawable;I)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/ninja/engine/MF;->setTint(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setTintList(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/oOOOOoO;->OooOOOO(Landroid/graphics/drawable/Drawable;Landroid/content/res/ColorStateList;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/ninja/engine/MF;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/oOOOOoO;->OooOOOo(Landroid/graphics/drawable/Drawable;Landroid/graphics/PorterDuff$Mode;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/ninja/engine/MF;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setVisible(ZZ)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/MF;

    .line 13
    .line 14
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/MF;->setVisible(ZZ)Z

    .line 15
    .line 16
    .line 17
    invoke-super {p0, p1, p2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public start()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast v0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/graphics/drawable/AnimatedVectorDrawable;->start()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0OO:Landroid/animation/AnimatorSet;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->isStarted()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 23
    .line 24
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0OO:Landroid/animation/AnimatorSet;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public stop()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LF;->OooOOoo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast v0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/graphics/drawable/AnimatedVectorDrawable;->stop()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00O0o0o;->OooOo00:Lcom/ninja/engine/o00O0o0o$OooO0OO;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/ninja/engine/o00O0o0o$OooO0OO;->OooO0OO:Landroid/animation/AnimatorSet;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->end()V

    .line 16
    .line 17
    .line 18
    return-void
.end method
