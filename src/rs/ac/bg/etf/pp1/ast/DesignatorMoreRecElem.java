// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class DesignatorMoreRecElem extends DesignatorMore {

    private DesignatorMore DesignatorMore;
    private DesignatorEnumArrayName DesignatorEnumArrayName;
    private Expr Expr;

    public DesignatorMoreRecElem (DesignatorMore DesignatorMore, DesignatorEnumArrayName DesignatorEnumArrayName, Expr Expr) {
        this.DesignatorMore=DesignatorMore;
        if(DesignatorMore!=null) DesignatorMore.setParent(this);
        this.DesignatorEnumArrayName=DesignatorEnumArrayName;
        if(DesignatorEnumArrayName!=null) DesignatorEnumArrayName.setParent(this);
        this.Expr=Expr;
        if(Expr!=null) Expr.setParent(this);
    }

    public DesignatorMore getDesignatorMore() {
        return DesignatorMore;
    }

    public void setDesignatorMore(DesignatorMore DesignatorMore) {
        this.DesignatorMore=DesignatorMore;
    }

    public DesignatorEnumArrayName getDesignatorEnumArrayName() {
        return DesignatorEnumArrayName;
    }

    public void setDesignatorEnumArrayName(DesignatorEnumArrayName DesignatorEnumArrayName) {
        this.DesignatorEnumArrayName=DesignatorEnumArrayName;
    }

    public Expr getExpr() {
        return Expr;
    }

    public void setExpr(Expr Expr) {
        this.Expr=Expr;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DesignatorMore!=null) DesignatorMore.accept(visitor);
        if(DesignatorEnumArrayName!=null) DesignatorEnumArrayName.accept(visitor);
        if(Expr!=null) Expr.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorMore!=null) DesignatorMore.traverseTopDown(visitor);
        if(DesignatorEnumArrayName!=null) DesignatorEnumArrayName.traverseTopDown(visitor);
        if(Expr!=null) Expr.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorMore!=null) DesignatorMore.traverseBottomUp(visitor);
        if(DesignatorEnumArrayName!=null) DesignatorEnumArrayName.traverseBottomUp(visitor);
        if(Expr!=null) Expr.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DesignatorMoreRecElem(\n");

        if(DesignatorMore!=null)
            buffer.append(DesignatorMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesignatorEnumArrayName!=null)
            buffer.append(DesignatorEnumArrayName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Expr!=null)
            buffer.append(Expr.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [DesignatorMoreRecElem]");
        return buffer.toString();
    }
}
