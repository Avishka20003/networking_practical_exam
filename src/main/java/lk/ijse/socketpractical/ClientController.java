package lk.ijse.socketpractical;


import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.io.*;
import java.net.Socket;
import java.net.URL;
import java.util.ResourceBundle;

public class ClientHandler implements Initializable {

    public ImageView pfp;
    public TextField usernameField;
    public Button connectBtn;
    public Button disconnectBtn;
    public ScrollPane scrollPane;
    public VBox chatDisplay;
    public TextField msgInput;
    public Button imageUploader;
    public Button sendBtn;

    private Socket socket;
    private DataOutputStream dOS;
    private DataInputStream dIS;
    private String username = "";
    private boolean isConnected = false;


    public void disconnectFromServer(ActionEvent actionEvent) {
    }

    public void imageUploadOnAction(ActionEvent actionEvent) {
    }

    public void sendMsg(ActionEvent actionEvent) {
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

    public void connectToServer(ActionEvent actionEvent) {
        if (isConnected) {
            showAlert("Already connected to server!");
            return;
        }

        username = usernameField.getText().trim();
        if (username.isEmpty()) {
            showAlert("Please enter a username!");
            return;
        }

        new Thread(() -> {
            try {
                socket = new Socket("localhost", 5000);
                dOS = new DataOutputStream(socket.getOutputStream());
                dIS = new DataInputStream(socket.getInputStream());

                dOS.writeUTF(username);
                dOS.flush();

                isConnected = true;

                Platform.runLater(() -> {
                    setChatControlsEnabled(true);
                    connectBtn.setDisable(true);
                    disconnectBtn.setDisable(false);
                    usernameField.setDisable(true);
                    displaySystemMessage("Connected to server as: " + username);
                });

                while (isConnected && !socket.isClosed()) {
                    try {
                        String type = dIS.readUTF();

                        if (type.equals("TEXT")) {
                            String message = dIS.readUTF();

                        } else if (type.equals("IMAGE")) {
                            int size = dIS.readInt();
                            byte[] imageBytes = new byte[size];
                            dIS.readFully(imageBytes);

                            String imageDescription = dIS.readUTF();
                            InputStream in = new ByteArrayInputStream(imageBytes);
                            Image image = new Image(in);
                            //Platform.runLater(() -> displayImage(image, getSenderType(imageDescription)));
                        }
                    } catch (IOException e) {
                        if (isConnected) {
                            Platform.runLater(() -> displaySystemMessage("Disconnected from server"));
                        }
                        break;
                    }
                }
            } catch (IOException e) {
                Platform.runLater(() -> {
                    showAlert("Cannot connect to server. Make sure server is running.");
                    displaySystemMessage("Connection failed");
                });
            }
        }).start();
    }

    private void displaySystemMessage(String connectionFailed) {
    }

    private void setChatControlsEnabled(boolean b) {

    }

    private void showAlert(String s) {

    }

    public void displayImage(Image image, String senderType) {

    }

    public void displayMsg(String message, String senderType) {

    }
}
