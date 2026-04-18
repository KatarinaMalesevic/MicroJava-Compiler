// generated with ast extension for cup
// version 0.8
// 15/1/2026 9:11:4


package rs.ac.bg.etf.pp1.ast;

public class SwitchCaseYes extends SwitchCase {

    private SwitchCase SwitchCase;
    private CaseLabel CaseLabel;
    private StatementList StatementList;

    public SwitchCaseYes (SwitchCase SwitchCase, CaseLabel CaseLabel, StatementList StatementList) {
        this.SwitchCase=SwitchCase;
        if(SwitchCase!=null) SwitchCase.setParent(this);
        this.CaseLabel=CaseLabel;
        if(CaseLabel!=null) CaseLabel.setParent(this);
        this.StatementList=StatementList;
        if(StatementList!=null) StatementList.setParent(this);
    }

    public SwitchCase getSwitchCase() {
        return SwitchCase;
    }

    public void setSwitchCase(SwitchCase SwitchCase) {
        this.SwitchCase=SwitchCase;
    }

    public CaseLabel getCaseLabel() {
        return CaseLabel;
    }

    public void setCaseLabel(CaseLabel CaseLabel) {
        this.CaseLabel=CaseLabel;
    }

    public StatementList getStatementList() {
        return StatementList;
    }

    public void setStatementList(StatementList StatementList) {
        this.StatementList=StatementList;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(SwitchCase!=null) SwitchCase.accept(visitor);
        if(CaseLabel!=null) CaseLabel.accept(visitor);
        if(StatementList!=null) StatementList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(SwitchCase!=null) SwitchCase.traverseTopDown(visitor);
        if(CaseLabel!=null) CaseLabel.traverseTopDown(visitor);
        if(StatementList!=null) StatementList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(SwitchCase!=null) SwitchCase.traverseBottomUp(visitor);
        if(CaseLabel!=null) CaseLabel.traverseBottomUp(visitor);
        if(StatementList!=null) StatementList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("SwitchCaseYes(\n");

        if(SwitchCase!=null)
            buffer.append(SwitchCase.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CaseLabel!=null)
            buffer.append(CaseLabel.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(StatementList!=null)
            buffer.append(StatementList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [SwitchCaseYes]");
        return buffer.toString();
    }
}
