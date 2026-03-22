public class stringExample {
    public static void main(String[] args) {
        String name = "Sagar";

        System.out.println(name.length());
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());

        String trimName ="    hello    ".trim();
        System.out.println(trimName);

        System.out.println(name.substring(1,4));
        System.out.println(trimName.replace('e','l'));

        System.out.println(name.startsWith("Sa"));
        System.out.println(name.charAt(2));
        System.out.println(name.indexOf("g"));

        System.out.println(name.equals("Sagar"));
        System.out.println(name.equalsIgnoreCase("sagar"));

    }
}
