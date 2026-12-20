.class public final synthetic Lcom/ninja/engine/oOo00Ooo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/volley/Response$Listener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oOOO0000;

.field public final synthetic OooOo0:Landroidx/appcompat/app/OooO00o;

.field public final synthetic OooOo00:Ljava/lang/String;

.field public final synthetic OooOo0O:Ljava/lang/String;

.field public final synthetic OooOo0o:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/oOOO0000;Ljava/lang/String;Landroidx/appcompat/app/OooO00o;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOo00Ooo;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    iput-object p2, p0, Lcom/ninja/engine/oOo00Ooo;->OooOo00:Ljava/lang/String;

    iput-object p3, p0, Lcom/ninja/engine/oOo00Ooo;->OooOo0:Landroidx/appcompat/app/OooO00o;

    iput-object p4, p0, Lcom/ninja/engine/oOo00Ooo;->OooOo0O:Ljava/lang/String;

    iput-object p5, p0, Lcom/ninja/engine/oOo00Ooo;->OooOo0o:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onResponse(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00Ooo;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    iget-object v1, p0, Lcom/ninja/engine/oOo00Ooo;->OooOo00:Ljava/lang/String;

    iget-object v2, p0, Lcom/ninja/engine/oOo00Ooo;->OooOo0:Landroidx/appcompat/app/OooO00o;

    iget-object v3, p0, Lcom/ninja/engine/oOo00Ooo;->OooOo0O:Ljava/lang/String;

    iget-object v4, p0, Lcom/ninja/engine/oOo00Ooo;->OooOo0o:Ljava/lang/String;

    move-object v5, p1

    check-cast v5, Ljava/lang/String;

    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oOOO0000;->o00O0O00(Lcom/ninja/engine/oOOO0000;Ljava/lang/String;Landroidx/appcompat/app/OooO00o;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
