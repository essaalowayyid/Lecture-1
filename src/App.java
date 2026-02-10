public class App {
    public static void main(String[] args) throws Exception {
        // System.out.println("Hello, World!");

        final int Countries = 8;
        final int medals = 3; 
        // int [][] counts = new int [Countries][medals];

        String COUNTRIES [] = 
            {
                "Canada",
                "Saudi Arabia",
                "China",
                "Germany",
                "Korea",
                "Japan",
                "Russia",
                "United States"
            };

            int [][] COUNTS = 
            {
                {1,2,1},
                {3,2,1},
                {1,1,0},
                {3,3,3},
                {3,1,2},
                {1,1,1},
                {0,1,2},
                {3,1,0},
            };


            System.out.println("The World Championship For Golden Metal");

            // print countries, count and row totals
        for (int i = 0; i < Countries; i++) {
            // process the ith row
            System.out.printf("%15s", COUNTRIES[i]);
            int total = 0;
            for (int j = 0; j < medals; j++) {

                System.out.printf("%8d", COUNTS[i][j]);
                total = total + COUNTS[i][j];
            };
                 System.out.printf("%8d\n", total);


            // System.out.printf("%8", counts[i][j]);


        }
        // System.out.println(); // start a new line at tyhe end of the row
    }


}
