
package de.dkfz.esr.transmissionlibrary.config;

import de.dkfz.esr.json_library.GsonClass;
import java.util.List;

public class Manifest extends GsonClass {

    private List<File> files;
    private List<File> directories;

    public Manifest() {
    }

    public Manifest(List<File> files, List<File> directories) {
        this.files = files;
        this.directories = directories;
    }

    public List<File> getFiles() {
        return files;
    }

    public void setFiles(List<File> files) {
        this.files = files;
    }

    public List<File> getDirectories() {
        return directories;
    }

    public void setDirectories(List<File> directories) {
        this.directories = directories;
    }
}
