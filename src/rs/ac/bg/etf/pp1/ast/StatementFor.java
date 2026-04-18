// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class StatementFor extends Statement {

    private DesignatorStatementOnce DesignatorStatementOnce;
    private ForConditionStart ForConditionStart;
    private ConditionOnce ConditionOnce;
    private ForUpdateStart ForUpdateStart;
    private DesignatorStatementOnce DesignatorStatementOnce1;
    private ForBodyStart ForBodyStart;
    private Statement Statement;

    public StatementFor (DesignatorStatementOnce DesignatorStatementOnce, ForConditionStart ForConditionStart, ConditionOnce ConditionOnce, ForUpdateStart ForUpdateStart, DesignatorStatementOnce DesignatorStatementOnce1, ForBodyStart ForBodyStart, Statement Statement) {
        this.DesignatorStatementOnce=DesignatorStatementOnce;
        if(DesignatorStatementOnce!=null) DesignatorStatementOnce.setParent(this);
        this.ForConditionStart=ForConditionStart;
        if(ForConditionStart!=null) ForConditionStart.setParent(this);
        this.ConditionOnce=ConditionOnce;
        if(ConditionOnce!=null) ConditionOnce.setParent(this);
        this.ForUpdateStart=ForUpdateStart;
        if(ForUpdateStart!=null) ForUpdateStart.setParent(this);
        this.DesignatorStatementOnce1=DesignatorStatementOnce1;
        if(DesignatorStatementOnce1!=null) DesignatorStatementOnce1.setParent(this);
        this.ForBodyStart=ForBodyStart;
        if(ForBodyStart!=null) ForBodyStart.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
    }

    public DesignatorStatementOnce getDesignatorStatementOnce() {
        return DesignatorStatementOnce;
    }

    public void setDesignatorStatementOnce(DesignatorStatementOnce DesignatorStatementOnce) {
        this.DesignatorStatementOnce=DesignatorStatementOnce;
    }

    public ForConditionStart getForConditionStart() {
        return ForConditionStart;
    }

    public void setForConditionStart(ForConditionStart ForConditionStart) {
        this.ForConditionStart=ForConditionStart;
    }

    public ConditionOnce getConditionOnce() {
        return ConditionOnce;
    }

    public void setConditionOnce(ConditionOnce ConditionOnce) {
        this.ConditionOnce=ConditionOnce;
    }

    public ForUpdateStart getForUpdateStart() {
        return ForUpdateStart;
    }

    public void setForUpdateStart(ForUpdateStart ForUpdateStart) {
        this.ForUpdateStart=ForUpdateStart;
    }

    public DesignatorStatementOnce getDesignatorStatementOnce1() {
        return DesignatorStatementOnce1;
    }

    public void setDesignatorStatementOnce1(DesignatorStatementOnce DesignatorStatementOnce1) {
        this.DesignatorStatementOnce1=DesignatorStatementOnce1;
    }

    public ForBodyStart getForBodyStart() {
        return ForBodyStart;
    }

    public void setForBodyStart(ForBodyStart ForBodyStart) {
        this.ForBodyStart=ForBodyStart;
    }

    public Statement getStatement() {
        return Statement;
    }

    public void setStatement(Statement Statement) {
        this.Statement=Statement;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DesignatorStatementOnce!=null) DesignatorStatementOnce.accept(visitor);
        if(ForConditionStart!=null) ForConditionStart.accept(visitor);
        if(ConditionOnce!=null) ConditionOnce.accept(visitor);
        if(ForUpdateStart!=null) ForUpdateStart.accept(visitor);
        if(DesignatorStatementOnce1!=null) DesignatorStatementOnce1.accept(visitor);
        if(ForBodyStart!=null) ForBodyStart.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorStatementOnce!=null) DesignatorStatementOnce.traverseTopDown(visitor);
        if(ForConditionStart!=null) ForConditionStart.traverseTopDown(visitor);
        if(ConditionOnce!=null) ConditionOnce.traverseTopDown(visitor);
        if(ForUpdateStart!=null) ForUpdateStart.traverseTopDown(visitor);
        if(DesignatorStatementOnce1!=null) DesignatorStatementOnce1.traverseTopDown(visitor);
        if(ForBodyStart!=null) ForBodyStart.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorStatementOnce!=null) DesignatorStatementOnce.traverseBottomUp(visitor);
        if(ForConditionStart!=null) ForConditionStart.traverseBottomUp(visitor);
        if(ConditionOnce!=null) ConditionOnce.traverseBottomUp(visitor);
        if(ForUpdateStart!=null) ForUpdateStart.traverseBottomUp(visitor);
        if(DesignatorStatementOnce1!=null) DesignatorStatementOnce1.traverseBottomUp(visitor);
        if(ForBodyStart!=null) ForBodyStart.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("StatementFor(\n");

        if(DesignatorStatementOnce!=null)
            buffer.append(DesignatorStatementOnce.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForConditionStart!=null)
            buffer.append(ForConditionStart.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConditionOnce!=null)
            buffer.append(ConditionOnce.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForUpdateStart!=null)
            buffer.append(ForUpdateStart.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesignatorStatementOnce1!=null)
            buffer.append(DesignatorStatementOnce1.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForBodyStart!=null)
            buffer.append(ForBodyStart.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [StatementFor]");
        return buffer.toString();
    }
}
