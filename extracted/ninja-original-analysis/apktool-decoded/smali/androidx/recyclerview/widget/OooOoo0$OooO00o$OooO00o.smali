.class public Landroidx/recyclerview/widget/OooOoo0$OooO00o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/recyclerview/widget/OooOoo0$OooO0Oo;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooOoo0$OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/ooOOoO00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/ooOOoO00<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooO0O0:Landroidx/recyclerview/widget/OooOoo0$OooO00o;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooOoo0$OooO00o;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOoo0$OooO00o$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/OooOoo0$OooO00o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Lcom/ninja/engine/ooOOoO00;

    invoke-direct {p1}, Lcom/ninja/engine/ooOOoO00;-><init>()V

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOoo0$OooO00o$OooO00o;->OooO00o:Lcom/ninja/engine/ooOOoO00;

    return-void
.end method


# virtual methods
.method public OooO00o(J)J
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoo0$OooO00o$OooO00o;->OooO00o:Lcom/ninja/engine/ooOOoO00;

    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/ooOOoO00;->OooOO0(J)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoo0$OooO00o$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/OooOoo0$OooO00o;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOoo0$OooO00o;->OooO0O0()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOoo0$OooO00o$OooO00o;->OooO00o:Lcom/ninja/engine/ooOOoO00;

    invoke-virtual {v1, p1, p2, v0}, Lcom/ninja/engine/ooOOoO00;->OooOo00(JLjava/lang/Object;)V

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide p1

    return-wide p1
.end method
