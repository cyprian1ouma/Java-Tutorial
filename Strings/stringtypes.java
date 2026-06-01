
class stringtype {

    public static void main(String[] args) {
        String name = "Cyprian";
        String name1 = "Ouma";
        System.out.println(name);
        System.out.println(name1);

        // types of strings
        // 1. mutable strings -> these are string that can be changed after they are created. In java, we have StringBuilder and StringBuffer classes that provide mutable string functionality.
        // 2. immutable strings -> these are string that cannot be changed after they are created. In java, we have String class that provides immutable string functionality.
        // mutable strings
        StringBuilder mutableString = new StringBuilder("Hello");
        mutableString.append(" World");
        System.out.println(mutableString);
        StringBuffer mutableStringBuffer = new StringBuffer("Nairobi");
        mutableStringBuffer.append(" Kenya");
        System.out.println(mutableStringBuffer);

        String countryname = mutableStringBuffer.toString();
        System.out.println(countryname);
        // immutable strings
        String immutableString = "Hi";
        immutableString = immutableString + " World";
        System.out.println(immutableString);
    }
}
