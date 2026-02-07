package org.example;

//import jdk.vm.ci.hotspot.HotSpotCallingConventionType;
import org.example.entity.Command;
import org.example.service.CommandService;
import org.example.service.Dbservice;

import java.util.*;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CommandService commandService = new CommandService();
        Dbservice dbservice = new Dbservice();

        System.out.println("In- memory DB started");
        System.out.println("Commands: PUT key value[ttl], GET key, DELETE key, START, STOP,EXIT");

        while (true) {
            try {
                System.out.println("> ");
                String input = sc.nextLine().trim();
                if (input.isEmpty()) continue;
                Command command = commandService.parse(input);

                switch (command.type) {
                    case PUT:
                        if (command.ttl != -1) {
                            dbservice.put(command.key, command.rawValue, command.ttl);
                        } else {
                            dbservice.put(command.key, command.rawValue);
                        }
                        System.out.println("OK");
                        break;

                    case GET:
                        Object value = dbservice.get(command.key);
                        System.out.println(value);
                        break;

                    case DELETE:
                        dbservice.delete(command.key);
                        System.out.println("Ok");
                        break;

                    case START:
                        dbservice.start();
                        System.out.println("DB Started");
                        break;

                    case STOP:
                        dbservice.stop();
                        System.out.println("DN Stopped");
                        break;

                    case EXIT:
                        System.out.println("Exiting...");
                        break;

                    case SHOW:
                        dbservice.showDB();
                        break;
                }


            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }
}

