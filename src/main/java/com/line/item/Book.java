package com.line.item;

public class Book extends LibraryItem{
    private String author;

    public Book(final long id, final String title,final String author){
        super(id,title,0.50,ItemTypes.BOOK);
        this.author = author;
    }
    public String getAuthor(){
        return this.author;
    }

    @Override
    public String getExtraDetail(){
        return "Author: "+ this.author;
    }

    @Override
    public boolean validateExtraAttribute(){
        if(author.isBlank()){
            System.out.println("author must be not blank");
            return false;
        }
        return true;
    }


}
