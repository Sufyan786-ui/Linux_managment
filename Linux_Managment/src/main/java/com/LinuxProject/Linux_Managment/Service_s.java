package com.LinuxProject.Linux_Managment;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

@Service
public class Service_s {

   public String getInfo(String type) {


    try {

        ProcessBuilder processBuilder;

        switch (type) {

            case "uname":
                processBuilder = new ProcessBuilder("whoami");
                break;

            case "directory":
                processBuilder = new ProcessBuilder("pwd");
                break;

            case "os":
                processBuilder = new ProcessBuilder("uname", "-a");
                break;

            case "java":
                processBuilder = new ProcessBuilder("java", "-version");
                break;

            case "ram":
                processBuilder = new ProcessBuilder("free", "-h");
                break;

            case "cpu":
                processBuilder = new ProcessBuilder("lscpu");
                break;

            case "process":
                processBuilder = new ProcessBuilder("ps", "-ef");
                break;

            case "ls":
                processBuilder = new ProcessBuilder("ls", "-la");
                break;

            default:
                return "Invalid Command";
        }

        Process process = processBuilder.start();

        Scanner sc;

        // java -version prints to stderr
        if (type.equals("java")) {
            sc = new Scanner(process.getErrorStream());
        } else {
            sc = new Scanner(process.getInputStream());
        }

        StringBuilder output = new StringBuilder();

        while (sc.hasNextLine()) {
            output.append(sc.nextLine()).append("\n");
        }

        sc.close();
        process.waitFor();

        return output.toString();

    } catch (Exception e) {
        e.printStackTrace();
        return "Error : " + e.getMessage();
    }
}

public void create(String path,String foldername){
    try{
        Files.createDirectory(Path.of(path,foldername));
    }
   catch (IOException e) {
    e.printStackTrace();
    
    }
}

public void createfile(String path, String filename)throws IOException{
    Files.createFile(Path.of(path,filename));
}
  public void delete(String path, String name) throws Exception {

        Files.delete(Path.of(path, name));

    }

    // Rename File/Folder
    public void rename(String path, String oldName, String newName) throws Exception {

        Files.move(
                Path.of(path, oldName),
                Path.of(path, newName)
        );

    }

    // Copy File
    public void copy(String path, String source, String destination) throws Exception {

        Files.copy(
                Path.of(path, source),
                Path.of(path, destination)
        );

    }

    // Move File
    public void move(String path, String source, String destination) throws Exception {

        Files.move(
                Path.of(path, source),
                Path.of(path, destination)
        );

    }

    // Read File
    public String read(String path, String fileName) throws Exception {

        return Files.readString(
                Path.of(path, fileName)
        );

    }

    // Write File
    public void write(String path, String fileName, String content) throws Exception {

        Files.writeString(
                Path.of(path, fileName),
                content
        );

    }

    // List Files
    public List<String> list(String path) throws Exception {

        return Files.list(Path.of(path))
                .map(file -> file.getFileName().toString())
                .toList();

    }

}

