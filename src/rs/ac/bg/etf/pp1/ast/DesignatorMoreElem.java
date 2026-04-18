// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class DesignatorMoreElem extends DesignatorMore {

    private DesignatorEnumArrayName DesignatorEnumArrayName;
    private Expr Expr;

    public DesignatorMoreElem (DesignatorEnumArrayName DesignatorEnumArrayName, Expr Expr) {
        this.DesignatorEnumArrayName=DesignatorEnumArrayName;
        if(DesignatorEnumArrayName!=null) DesignatorEnumArrayName.setParent(this);
        this.Expr=Expr;
        if(Expr!=null) Expr.setParent(this);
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
        if(DesignatorEnumArrayName!=null) DesignatorEnumArrayName.accept(visitor);
        if(Expr!=null) Expr.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorEnumArrayName!=null) DesignatorEnumArrayName.traverseTopDown(visitor);
        if(Expr!=null) Expr.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorEnumArrayName!=null) DesignatorEnumArrayName.traverseBottomUp(visitor);
        if(Expr!=null) Expr.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("DesignatorMoreElem(\n");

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
        buffer.append(") [DesignatorMoreElem]");
        return buffer.toString();
    }
}
