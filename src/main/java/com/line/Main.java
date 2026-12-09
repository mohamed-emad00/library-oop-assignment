package com.line;

import com.line.item.Book;
import com.line.item.DVD;
import com.line.item.LibraryItem;
import com.line.item.Magazine;
import com.line.library.Library;
import com.line.member.Member;
import com.line.member.Student;
import com.line.member.Teacher;

import java.util.Scanner;


public class Main {

    public static void printMenu(){
        System.out.println("1. Add item");
        System.out.println("2. Register member");
        System.out.println("3. Display items");
        System.out.println("4. Display members");
        System.out.println("5. Borrow item");
        System.out.println("6. Return item");
        System.out.println("0. Exit");
        System.out.println("--------------------------");
    }
    public static void printAvailableItemTypes(){
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");
    }
    public static void printAvailableMemberTypes(){
        System.out.println("1. Student");
        System.out.println("2. Teacher");
    }

    static void main() {
        final Scanner scan = new Scanner(System.in);
        final Library library = new Library();
        byte option;
        do{
            printMenu();
            System.out.print("Enter the option: ");
            option = scan.nextByte();
            scan.nextLine();
            switch (option){
                case 1:
                    printAvailableItemTypes();
                    System.out.print("Enter the option to choose between types of items: ");
                    byte itemTypeOption = scan.nextByte();
                    scan.nextLine();
                    LibraryItem libraryItem = null;
                    long id;
                    String title;
                    switch (itemTypeOption){
                        case 1:
                            System.out.println("Enter the book info:-");
                            System.out.print("Enter the book id: ");
                            id = scan.nextLong();
                            scan.nextLine();
                            System.out.print("Enter the book title: ");
                            title = scan.nextLine();
                            System.out.print("Enter the book author: ");
                            String author = scan.nextLine();
                            libraryItem = new Book(id,title,author);
                            break;
                        case 2:
                            System.out.println("Enter the magazine info:-");
                            System.out.print("Enter the magazine id: ");
                            id = scan.nextLong();
                            scan.nextLine();
                            System.out.print("Enter the magazine title: ");
                            title = scan.nextLine();
                            System.out.print("Enter the magazine issue number: ");
                            long issueNumber = scan.nextLong();
                            scan.nextLine();
                            libraryItem = new Magazine(id,title,issueNumber);
                            break;
                        case 3:
                            System.out.println("Enter the DVD info:-");
                            System.out.print("Enter the DVD id: ");
                            id = scan.nextLong();
                            scan.nextLine();
                            System.out.print("Enter the DVD title: ");
                            title = scan.nextLine();
                            System.out.print("Enter the DVD duration: ");
                            int duration = scan.nextInt();
                            scan.nextLine();
                            libraryItem = new DVD(id,title,duration);
                            break;
                        default:
                            System.out.println("Invalid type option");
                    }
                    if(libraryItem != null && library.addItem(libraryItem)){
                        System.out.println("the item added successfully with detail:-\n" +libraryItem.getSummary());
                    }else{
                        System.out.println("the Entered item cannot be added");
                    }
                    break;
                case 2:
                    printAvailableMemberTypes();
                    System.out.print("Enter the option to choose between member types: ");
                    byte memberOption = scan.nextByte();
                    scan.nextLine();
                    Member member = null;
                    long memberId;
                    String memberName;
                    switch(memberOption){
                        case 1:
                            System.out.println("Enter the student info :-");
                            System.out.print("Enter the student id: ");
                            memberId = scan.nextLong();
                            scan.nextLine();
                            System.out.print("Enter the student name: ");
                            memberName = scan.nextLine();
                            System.out.print("Enter the student grade: ");
                            int grade = scan.nextInt();
                            scan.nextLine();
                            member = new Student(memberId,memberName,grade);
                            break;
                        case 2:
                            System.out.println("Enter the teacher info:-");
                            System.out.print("Enter the teacher id: ");
                            memberId = scan.nextLong();
                            scan.nextLine();
                            System.out.print("Enter the teacher name: ");
                            memberName = scan.nextLine();
                            System.out.print("Enter the teacher department: ");
                            String department = scan.nextLine();
                            member = new Teacher(memberId,memberName,department);
                            break;
                        default:
                            System.out.println("Invalid option");
                    }
                    if(member != null && library.registerMember(member)){
                        System.out.println("the member successfully registered with info:-\n" + member.getSummary());
                    }else{
                        System.out.println("the Entered member failed to register");
                    }
                    break;
                case 3:
                    library.displayItems();
                    break;
                case 4:
                    library.displayMembers();
                    break;
                case 5:
                    System.out.println("-----------BORROW---------------");
                    System.out.print("Enter the member id to borrow the item: ");
                    long memberIdToBorrow = scan.nextLong();
                    scan.nextLine();
                    System.out.print("Enter the item id: ");
                    long itemIdToBorrow = scan.nextLong();
                    scan.nextLine();
                    if(library.borrowItem(memberIdToBorrow,itemIdToBorrow)){
                        System.out.println("successfully borrowed the item to the member");
                    }else{
                        System.out.println("failed to borrow the the item to the member");
                    }
                    break;
                case 6:
                    System.out.println("------------RETURN------------");
                    System.out.print("Enter the member id to return the item: ");
                    long memberIdToReturn = scan.nextLong();
                    scan.nextLine();
                    System.out.print("Enter the item id: ");
                    long itemIdToReturn = scan.nextLong();
                    scan.nextLine();
                    System.out.print("Enter the number of late days: ");
                    int noLateDays = scan.nextInt();
                    scan.nextLine();
                    double fee = library.returnItem(memberIdToReturn,itemIdToReturn,noLateDays);
                    if( fee >= 0){
                        System.out.println("Fee: " + fee + " EGP");
                    }else {
                        System.out.println("Failed to return the item from the member");
                    }
                    break;
                case 0:
                    System.out.println("Thank you for using our system GoodBye ( - v - )");
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }while (option != 0);

    }
}
