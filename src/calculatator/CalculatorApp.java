package calculatator;

import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.stage.Stage;
import javafx.scene.*;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.geometry.Pos;


public class CalculatorApp extends Application {
	private double firstNumber;
	private double secondNumber;
	private String operator;
	@Override
	public void start(Stage primaryStage)  {
		
		// set stage title
		
		primaryStage.setTitle("Calculator GDK");
		
		// create grid, create scene, and add grid to scene
		
		GridPane grid = new GridPane();
		grid.setAlignment(Pos.TOP_CENTER);
		grid.setVgap(10);
		grid.setHgap(10);
		Scene scene = new Scene(grid, 300, 400);
		TextField screen = new TextField();
		screen.setEditable(false);
		
		ButtonHabdler actions = new ButtonHabdler(screen);
		
		grid.add(screen, 0, 0, 4, 1);
		screen.setPrefWidth(270);
		screen.setPrefHeight(40);
		screen.setStyle("-fx-font-size: 24px; -fx-alignment: center-right");
		
		GridPane.setHalignment(screen, HPos.CENTER);
		
		//buttons of Operations
				Button addBtn = new Button(" + ");
				Button subBtn = new Button("-");
				Button mulBtn = new Button("*");
				Button divBtn = new Button("/");
				
				grid.add(addBtn, 0, 2);
				grid.add(subBtn, 1, 2);
				grid.add(mulBtn, 2, 2);
				grid.add(divBtn, 3, 2);
				
				addBtn.setPrefWidth(60);
				subBtn.setPrefWidth(60);
				mulBtn.setPrefWidth(60);
				divBtn.setPrefWidth(60);
				
		//Buttons of Numbers
				Button oneBtn = new Button("1");
				Button twoBtn = new Button("2");
				Button threeBtn = new Button("3");
				Button fourBtn = new Button("4");
				Button fiveBtn = new Button("5");
				Button sixBtn = new Button("6");
				Button sevenBtn = new Button("7");
				Button eightBtn = new Button("8");
				Button nineBtn = new Button("9");
				
				grid.add(sevenBtn, 0, 3);
				grid.add(eightBtn, 1, 3);
				grid.add(nineBtn, 2, 3);
				
				sevenBtn.setPrefWidth(60);
				eightBtn.setPrefWidth(60);
				nineBtn.setPrefWidth(60);
				
				grid.add(fourBtn, 0, 4);
				grid.add(fiveBtn, 1, 4);
				grid.add(sixBtn, 2, 4);
				
				fourBtn.setPrefWidth(60);
				fiveBtn.setPrefWidth(60);
				sixBtn.setPrefWidth(60);
				
				grid.add(oneBtn, 0, 5);
				grid.add(twoBtn, 1, 5);
				grid.add(threeBtn, 2, 5);
				
				oneBtn.setPrefWidth(60);
				twoBtn.setPrefWidth(60);
				threeBtn.setPrefWidth(60);
				
				
				//Buttons of 0 and other
				
				Button moduleBtn = new Button("%");
				Button zeroBtn = new Button("0");
				Button pointBtn = new Button(".");
				
				grid.add(moduleBtn, 0, 6);
				grid.add(zeroBtn, 1, 6);
				grid.add(pointBtn, 2, 6);
				
				moduleBtn.setPrefWidth(60);
				zeroBtn.setPrefWidth(60);
				pointBtn.setPrefWidth(60);
				
				
				//Clean all and clean one by one Buttons and equal sign
				
				
				Button deleteBtn = new Button("X");
				Button cleanBtn = new Button("C");
				Button equalBtn = new Button("=");
				
				grid.add(deleteBtn, 3, 3);
				grid.add(cleanBtn, 3, 4);
				grid.add(equalBtn, 3, 5);
				
				deleteBtn.setPrefWidth(60);
				cleanBtn.setPrefWidth(60);
				equalBtn.setPrefWidth(60);
				equalBtn.setStyle("-fx-background-color: #3545;");
				
				
				deleteBtn.setPrefHeight(43);
				cleanBtn.setPrefHeight(43);
				equalBtn.setPrefHeight(43);
				
				
		oneBtn.setOnAction(e -> actions.pressOne());
		twoBtn.setOnAction(e -> actions.pressTwo());
		threeBtn.setOnAction(e -> actions.pressThree());
		fourBtn.setOnAction(e -> actions.pressFour());
		fiveBtn.setOnAction(e -> actions.pressFive());
		sixBtn.setOnAction(e -> actions.pressSix());
		sevenBtn.setOnAction(e -> actions.pressSeven());
		eightBtn.setOnAction(e -> actions.pressEigth());
		nineBtn.setOnAction(e -> actions.pressNine());
		zeroBtn.setOnAction(e -> actions.pressZero());
		
		addBtn.setOnAction(e -> actions.pressAdd());
		subBtn.setOnAction(e -> actions.pressSub());
		mulBtn.setOnAction(e -> actions.pressMul());
		divBtn.setOnAction(e -> actions.pressDiv());
		pointBtn.setOnAction(e -> actions.pressPoint());
		
		moduleBtn.setOnAction(e -> actions.pressModul());
		equalBtn.setOnAction(e -> actions.pressEqual());
		cleanBtn.setOnAction(e -> actions.pressClean());
		
		deleteBtn.setOnAction(e -> actions.pressDelete());
		
		equalBtn.setOnAction(e -> {
		    String txt = screen.getText().trim();
	    if(txt.isEmpty() || ".".equals(txt)) {
		        screen.setText("0");
		        return;
		    }
	    
	    
		    try {
	        double value = Double.parseDouble(txt);   
		    
		        
		        screen.setText(String.valueOf(value));
		    } catch (NumberFormatException ex) {
		screen.setText("Error");  
	    }
		  
		});
		
		addBtn.setOnAction(e -> {
	    	
	    	
	    	firstNumber = Double.parseDouble(screen.getText());
	    	
	    	operator = "+";
	    	
	    	screen.clear();
	    });
		
		subBtn.setOnAction(e -> {
	    	
	    	
	    	firstNumber = Double.parseDouble(screen.getText());
	    	operator = "-";
	    	
	    	screen.clear();
	    });
		
		mulBtn.setOnAction(e -> {
	    	
	    	
	    	firstNumber = Double.parseDouble(screen.getText());
	    	operator = "*";
	    	
	    	screen.clear();
	    });
		
		
		divBtn.setOnAction(e -> {firstNumber = Double.parseDouble(screen.getText());  operator = "/";
	    	
	    	screen.clear();
	    });
		
		moduleBtn.setOnAction(e -> {
	    	
	    	firstNumber = Double.parseDouble(screen.getText());
	    	operator = "%";
	    	
	    	screen.clear();
	    });
		equalBtn.setOnAction(e -> {
	    	
	    	secondNumber = Double.parseDouble(screen.getText());
	    	double result = 0;
	    	
	    	switch(operator) {
	    	
	    		case "+":
	    			
	    			result = firstNumber + secondNumber;
	    			
	    			break;
	    			
	    		case "-":
	    			result = firstNumber - secondNumber;
	    			break;
	    		case "*":
	    			result = firstNumber * secondNumber;
	    			break;
	    		case "%":
	    			result = firstNumber % secondNumber;
	    			
	    			break;
	    			
	    		case "/":
	    			if(secondNumber != 0) {
	    			result = firstNumber / secondNumber;}
	    			else {
	    				
	    				screen.setText("Error");
	    				
	    				return;
	    			}break;
	    	}
	    	screen.setText(String.valueOf(result));
	    	
	    	//screen.clear();
		});
		
		//set scene and display stage
		
		primaryStage.setScene(scene);
		primaryStage.show();
	}
	public static void main(String[] args) {
		
		// start the application by calling its static launch() method
		
		launch(args);

	}

}
