.class public Landroidx/recyclerview/widget/OooO0Oo$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/recyclerview/widget/OooO0Oo;->OooO0oO(Ljava/util/List;Ljava/lang/Runnable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Ljava/util/List;

.field public final synthetic OooOo0:I

.field public final synthetic OooOo00:Ljava/util/List;

.field public final synthetic OooOo0O:Ljava/lang/Runnable;

.field public final synthetic OooOo0o:Landroidx/recyclerview/widget/OooO0Oo;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooO0Oo;Ljava/util/List;Ljava/util/List;ILjava/lang/Runnable;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo0o:Landroidx/recyclerview/widget/OooO0Oo;

    iput-object p2, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOOoo:Ljava/util/List;

    iput-object p3, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo00:Ljava/util/List;

    iput p4, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo0:I

    iput-object p5, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo0O:Ljava/lang/Runnable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    new-instance v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO00o;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO00o;-><init>(Landroidx/recyclerview/widget/OooO0Oo$OooO00o;)V

    invoke-static {v0}, Landroidx/recyclerview/widget/OooO;->OooO0O0(Landroidx/recyclerview/widget/OooO$OooO0O0;)Landroidx/recyclerview/widget/OooO$OooO0o0;

    move-result-object v0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo0o:Landroidx/recyclerview/widget/OooO0Oo;

    iget-object v1, v1, Landroidx/recyclerview/widget/OooO0Oo;->OooO0OO:Ljava/util/concurrent/Executor;

    new-instance v2, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO0O0;

    invoke-direct {v2, p0, v0}, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO0O0;-><init>(Landroidx/recyclerview/widget/OooO0Oo$OooO00o;Landroidx/recyclerview/widget/OooO$OooO0o0;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
