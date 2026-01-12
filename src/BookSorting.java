public class BookSorting {

    public static void sorter(String[] titles, String[] authors, int[] years) {
        int min;
        String tempTitle, tempAuthor;
        int tempYear;

        for (int i = 0; i < titles.length-1; i++) {
            min = i;
            for (int j = i; j < titles.length; j++) {
                if(titles[j].compareTo(titles[min]) < 0) min = j;
            }
            tempTitle = titles[i];
            tempAuthor = authors[i];
            tempYear = years[i];

            titles[i] = titles[min];
            authors[i] = authors[min];
            years[i] = years[min];

            titles[min] = tempTitle;
            authors[min] = tempAuthor;
            years[min] = tempYear;
        }

        for (int i = 0; i < titles.length; i++) {
            if (years[i] < 1991) {
                System.out.println(titles[i] + " - " + authors[i] + " - " + years[i]);
            }
        }
    }

    public static void main(String[] args) {
        sorter(
                new String[] {"Fahrenheit 451", "Brave New World", "The Catcher in the Rye", "Ahmedium"},
                new String[] {"Ray Bradbury", "Aldous Huxley", "J.D. Salinger", "Muhammed Muhammed"},
                new int[] {1953, 1932, 1951, 1991}
        );


    }
}
