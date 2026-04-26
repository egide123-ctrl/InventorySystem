package com.airtel.inventorysystem;
import com.airtel.inventorysystem.gui.JavaFxApplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InventorySystemApplication {

	public static void main(String[] args) {
	    javafx.application.Application.launch(JavaFxApplication.class, args);
	}

}
