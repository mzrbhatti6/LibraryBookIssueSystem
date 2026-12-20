public class LibraryBackend {


    public static void validateBookIssue(

            String name,
            String roll,
            String book,
            String category,
            boolean newEdition,
            boolean oldEdition,
            String issueDate,
            String returnDate

    )
            throws EmptyFieldException,
            InvalidRollNumberException,
            InvalidDateException,
            NullSelectionException {



        // Empty fields check

        if(name.isEmpty()
                ||
                roll.isEmpty()
                ||
                book.isEmpty()
                ||
                issueDate.isEmpty()
                ||
                returnDate.isEmpty()){


            throw new EmptyFieldException(
                    "Please fill all required fields"
            );

        }





        // Roll number check

        try{


            Integer.parseInt(roll);


        }

        catch(NumberFormatException e){


            throw new InvalidRollNumberException(
                    "Roll number must contain numbers only"
            );


        }







        // Category check

        if(category.equals("Select Category")){


            throw new NullSelectionException(
                    "Please select book category"
            );


        }





        // Edition check

        if(!newEdition && !oldEdition){


            throw new NullSelectionException(
                    "Please select book type"
            );


        }






        // Date check

        if(returnDate.compareTo(issueDate)<0){


            throw new InvalidDateException(
                    "Return date cannot be before issue date"
            );


        }



    }


}