package com.line.item;

public class DVD extends LibraryItem{
    private int durationMins;

    public DVD(final long id,final String title,final int durationMins){

        super(id,title,1.0,ItemTypes.DVD);
    }
    public int getDurationMins(){
        return this.durationMins;
    }
    @Override
    public String getExtraDetail(){
        return "Duration: " + this.durationMins + " minutes";
    }
    @Override
    public boolean validateExtraAttribute(){
        if(durationMins <= 0 ){
            System.out.println("duration must be greater than zero");
            return false;
        }
        return true;
    }
}
