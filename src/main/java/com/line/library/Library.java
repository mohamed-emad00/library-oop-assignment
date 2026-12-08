package com.line.library;

import com.line.item.LibraryItem;
import com.line.member.Member;

public class Library {
    private final LibraryItem[] libraryItems = new LibraryItem[10];
    private int itemCounter = 0;
    private final Member[] members = new Member[10];
    private int memberCounter = 0;

    public LibraryItem findItem(final long id){
        for(int i=0; i < itemCounter; i++){
            if(libraryItems[i].getId()== id){
                return libraryItems[i];
            }
        }
        return null;
    }
    public Member findMember(final long id){
        for(int i =0; i< memberCounter; i++){
            if(members[i].getId() == id){
                return members[i];
            }
        }
        return null;
    }

    public boolean addItem(final LibraryItem item){
        if(item == null){
            System.out.println("invalid item");
            return false;
        }
        if(itemCounter >= 10){
            System.out.println("The Library items is full\nMust be less than or equal 10");
            return false;
        }
        if(item.getId() < 0 || findItem(item.getId()) != null){
            System.out.println("item already exists ( id : " +item.getId() +" )");
            return false;
        }
        if(item.getTitle().isBlank()){
            System.out.println("title must be not blank");
            return false;
        }

        if(!item.validateExtraAttribute()){
            System.out.println("item is not valid");
        }


        libraryItems[itemCounter++] = item;
        return true;
    }
    public boolean registerMember(final Member member){
        if(member == null){
            System.out.println("Invalid member");
            return false;
        }
        if(memberCounter >= 10){
            System.out.println("The array of members is full\nMust be less than or equal 10");
            return false;
        }
        if(member.getId() <= 0 ){
            System.out.println("member id must be greater than or equal zero");
            return false;
        }
        if(findMember(member.getId()) != null){
            System.out.println("Member already exists with id = " + member.getId());
            return false;
        }
        if(member.getName().isBlank()){
            System.out.println("Member name must be not blank");
            return false;
        }
        if(!member.validateExtraAttributes()){
            System.out.println("Invalid member");
            return false;
        }
        members[memberCounter++] = member;
        return true;
    }
    public boolean borrowItem(final long memberId, final long itemId){
        final Member member = findMember(memberId);
        if(member == null){
            System.out.println("Member is not exists to borrow");
            return false;
        }
        final LibraryItem libraryItem = findItem(itemId);
        if(libraryItem == null){
            System.out.println("Item is not exists to borrow");
            return false;
        }
        if(!libraryItem.isAvailable()){
            System.out.println("item is not available");
            return false;
        }
        if(!member.canBorrow()){
            System.out.println("member cannot borrow cuz will exceed the limit: " +member.getBorrowingLimit() );
        }
        if(!libraryItem.borrowBy(member.getId())){
            System.out.println("item is already borrowed");
        }
        member.addBorrowed();
        return true;
    }
    public double returnItem(final long memberId,final long itemId,final int daysLate){
        final Member member = findMember(memberId);
        if(member == null){
            System.out.println("Member is not found");
            return -1;
        }
        final LibraryItem item = findItem(itemId);
        if(item == null){
            System.out.println("Item is not found");
            return -1;
        }
        if(daysLate < 0){
            System.out.println("days late must be greater than or equal zero");
            return -1;
        }
        if( item.getCurrentBorrowerId() != member.getId() ){
            System.out.println("member is not valid cuz is not hold that item");
            return -1;
        }
        if(!item.returnBy(member.getId())){
            System.out.println("member id is not valid");
            return -1;
        }
        member.removeBorrowed();
        return item.calculateLateFee(daysLate);
    }
    public void displayItems(){
        if(itemCounter > 0) {
            for (int i = 0; i < itemCounter; i++) {
                System.out.println("----------item(" + libraryItems[i].getClass().getName() + ")[" + i + "]--------");
                System.out.println(libraryItems[i].getSummary());
            }
        }else{
            System.out.println("there is no item to display");
        }
    }
    public void displayMembers(){
        if(memberCounter > 0){
            for(int i = 0; i < memberCounter; i++){
                System.out.println("------------Member(" + members[i].getClass().getName() + ")[" + i + "]----------");
                System.out.println(members[i].getSummary());
            }
        }else{
            System.out.println("there is no member to display");
        }
    }



}
