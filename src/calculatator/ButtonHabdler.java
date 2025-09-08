package calculatator;

import javafx.scene.control.*;


public class ButtonHabdler {
	
	private TextField screen;
	
	public ButtonHabdler(TextField screen) {
		this.screen = screen;
	}
	
	public void pressOne() {screen.appendText("1");}
		
	

	public void pressTwo() {screen.appendText("2");}



	public void pressThree() {screen.appendText("3");}
	
	public void pressFour() {screen.appendText("4");}
	
	public void pressFive() {screen.appendText("5");}
	
	public void pressSix() {screen.appendText("6");}
	
	public void pressSeven() {screen.appendText("7");}
	
	public void pressEigth() {screen.appendText("8");}
	
	public void pressNine() {screen.appendText("9");}
	
	public void pressAdd() {screen.appendText("+");}
	
	public void pressSub() {screen.appendText("-");}
	
	public void pressMul() {screen.appendText("*");}
	
	public void pressDiv() {screen.appendText("/");}
	
	public void pressModul() {screen.appendText("%");}
	
	public void pressEqual() {screen.appendText("= ...");}
	
	public void pressZero() {screen.appendText("0");}
	
	public void pressPoint() {screen.appendText(".");}
	
	//public void pressClean() {screen.appendText("0");}
	public void pressClean() {screen.clear();}
	
	public void pressDelete() {
        String current = screen.getText();
        if (!current.isEmpty()) {
            screen.setText(current.substring(0, current.length() - 1));}

}}


