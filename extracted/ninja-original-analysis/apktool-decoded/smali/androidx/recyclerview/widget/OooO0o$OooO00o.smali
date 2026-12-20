.class public final Landroidx/recyclerview/widget/OooO0o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooO0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO00o;,
        Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooO0OO:Landroidx/recyclerview/widget/OooO0o$OooO00o;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# instance fields
.field public final OooO00o:Z

.field public final OooO0O0:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Landroidx/recyclerview/widget/OooO0o$OooO00o;

    const/4 v1, 0x1

    sget-object v2, Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;->OooOOoo:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;

    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/OooO0o$OooO00o;-><init>(ZLandroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;)V

    sput-object v0, Landroidx/recyclerview/widget/OooO0o$OooO00o;->OooO0OO:Landroidx/recyclerview/widget/OooO0o$OooO00o;

    return-void
.end method

.method public constructor <init>(ZLandroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;)V
    .locals 0
    .param p2    # Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Landroidx/recyclerview/widget/OooO0o$OooO00o;->OooO00o:Z

    iput-object p2, p0, Landroidx/recyclerview/widget/OooO0o$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;

    return-void
.end method
