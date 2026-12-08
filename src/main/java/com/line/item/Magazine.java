package com.line.item;

public class Magazine extends LibraryItem{
    private long issueNumber;

    public Magazine(final long id ,final String title , final long issueNumber ){
        super(id,title,0.25, ItemTypes.MAGAZINE);
        this.issueNumber = issueNumber;
    }
    public long getIssueNumber(){
        return this.issueNumber;
    }
    @Override
    public String getExtraDetail(){
        return "Issue: " + this.issueNumber;
    }
    @Override
    public boolean validateExtraAttribute(){
        if(issueNumber <= 0 ){
            System.out.println("issue number must be greater than zero");
            return false;
        }
        return true;
    }

}
