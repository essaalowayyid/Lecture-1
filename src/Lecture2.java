class StringBuilderExample
{
    public static void main (String [] args)
    {
        String example = replaceCharString ("Now is the time ...", 't', "foobar");
        System.out.println (example);
    }

    static String replaceCharString (String s, char ch, String s2)
    {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++)
        {
             // checks the character at given index, if it will find it, it will proceed
            if (s.charAt(i) == ch){
                // adding the result of the the second string (replacement string) in the string builder
                result.append(s2);
            } else {
                    // if it didn't find the character, it will be adding the original string on the string builder and return it
                result.append(s.charAt(i));
            }



           
    

        }
        return result.toString ();
    }
}