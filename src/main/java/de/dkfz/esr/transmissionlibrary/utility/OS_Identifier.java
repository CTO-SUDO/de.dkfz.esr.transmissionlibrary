package de.dkfz.esr.transmissionlibrary.utility;


public class OS_Identifier {

    private static final String OS = System.getProperty("os.name").toLowerCase();
    public static boolean IS_WINDOWS = (OS.contains("win"));
    public static boolean IS_MAC = (OS.contains("mac"));
    public static boolean IS_UNIX = (OS.contains("nix")
        || OS.contains("nux") || OS.contains("aix")|| OS.contains("centos"));
    public static boolean IS_SOLARIS = (OS.contains("sunos"));

    private static OS_Identifier instance;

    private OS_Identifier() {
    }

    public static OS_Identifier get() {
        if (instance == null) {
            instance = new OS_Identifier();
        }
        return instance;
    }


    public String getOS(){
        if (IS_WINDOWS) {
            return "Windows";
        } else if (IS_MAC) {
            return "Mac";
        } else if (IS_UNIX) {
            return "Linux";
        } else if (IS_SOLARIS) {
            return "Solaris";
        } else {
            return "Other OS";
        }
    }

    public String getDefaultFilePath(){
        if (IS_WINDOWS) {
            return "C:\\ProgramData\\";
        } else if (IS_MAC) {
            return "/etc/";
        } else if (IS_UNIX) {
            return "/etc/";
        } else if (IS_SOLARIS) {
            return "/etc/";
        } else {
            return "Other OS";
        }
    }

}
