

import java.awt.Adjustable;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import jdk.internal.vm.annotation.Stable;
public class FXDriver extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Adjustable stage) throws Exception {
		FXMainPane root = new FXMainPane();
		stage.setScene(new Scene(root, 600, 350));
		stage.setTitle("Cybersecurity Encryption and Decryption");
		stage.show();
	}
}
