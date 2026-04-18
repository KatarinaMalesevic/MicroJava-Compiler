// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class ExprOptionsTernary extends ExprOptions {

    private Condition Condition;
    private TernaryExpr1 TernaryExpr1;
    private TernaryExpr2 TernaryExpr2;

    public ExprOptionsTernary (Condition Condition, TernaryExpr1 TernaryExpr1, TernaryExpr2 TernaryExpr2) {
        this.Condition=Condition;
        if(Condition!=null) Condition.setParent(this);
        this.TernaryExpr1=TernaryExpr1;
        if(TernaryExpr1!=null) TernaryExpr1.setParent(this);
        this.TernaryExpr2=TernaryExpr2;
        if(TernaryExpr2!=null) TernaryExpr2.setParent(this);
    }

    public Condition getCondition() {
        return Condition;
    }

    public void setCondition(Condition Condition) {
        this.Condition=Condition;
    }

    public TernaryExpr1 getTernaryExpr1() {
        return TernaryExpr1;
    }

    public void setTernaryExpr1(TernaryExpr1 TernaryExpr1) {
        this.TernaryExpr1=TernaryExpr1;
    }

    public TernaryExpr2 getTernaryExpr2() {
        return TernaryExpr2;
    }

    public void setTernaryExpr2(TernaryExpr2 TernaryExpr2) {
        this.TernaryExpr2=TernaryExpr2;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(Condition!=null) Condition.accept(visitor);
        if(TernaryExpr1!=null) TernaryExpr1.accept(visitor);
        if(TernaryExpr2!=null) TernaryExpr2.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Condition!=null) Condition.traverseTopDown(visitor);
        if(TernaryExpr1!=null) TernaryExpr1.traverseTopDown(visitor);
        if(TernaryExpr2!=null) TernaryExpr2.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Condition!=null) Condition.traverseBottomUp(visitor);
        if(TernaryExpr1!=null) TernaryExpr1.traverseBottomUp(visitor);
        if(TernaryExpr2!=null) TernaryExpr2.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ExprOptionsTernary(\n");

        if(Condition!=null)
            buffer.append(Condition.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(TernaryExpr1!=null)
            buffer.append(TernaryExpr1.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(TernaryExpr2!=null)
            buffer.append(TernaryExpr2.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ExprOptionsTernary]");
        return buffer.toString();
    }
}
