// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class StatementReturn extends Statement {

    private ExprOnce ExprOnce;

    public StatementReturn (ExprOnce ExprOnce) {
        this.ExprOnce=ExprOnce;
        if(ExprOnce!=null) ExprOnce.setParent(this);
    }

    public ExprOnce getExprOnce() {
        return ExprOnce;
    }

    public void setExprOnce(ExprOnce ExprOnce) {
        this.ExprOnce=ExprOnce;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ExprOnce!=null) ExprOnce.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ExprOnce!=null) ExprOnce.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ExprOnce!=null) ExprOnce.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("StatementReturn(\n");

        if(ExprOnce!=null)
            buffer.append(ExprOnce.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [StatementReturn]");
        return buffer.toString();
    }
}
