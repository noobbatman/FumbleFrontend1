package com.example.fumblefrontend;

import javafx.animation.Interpolator;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.geometry.Point2D;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.layout.AnchorPane;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HelloApplication extends Application {

    private final Random random = new Random();
    private static final int NUM_IMAGES = 30;
    private static final double IMAGE_RADIUS = 50;
    private Pane backgroundPane; // Make this a class field

    @Override
    public void start(Stage stage) {
        backgroundPane = new Pane();

        // --- The central content is modified here ---

        Label titleLabel = new Label("Fumble");
        titleLabel.setId("title-label");

        Label taglineLabel = new Label("Meet new, exciting people!");
        taglineLabel.setId("tagline-label");

        Button signUpButton = new Button("Sign up now!");
        signUpButton.setId("signup-button");

        // NEW: Create a clickable label for signing in
        Label signInLabel = new Label("Already have an account? Sign In");
        signInLabel.setId("signin-label");

        // MODIFIED: Add the new label to the VBox
        VBox foregroundContent = new VBox(20, titleLabel, taglineLabel, signUpButton, signInLabel);
        foregroundContent.setAlignment(Pos.CENTER);

        // --- The AnchorPane for the top-right button has been removed ---

        // The StackPane now only has two children
        StackPane root = new StackPane(backgroundPane, foregroundContent);
        Scene scene = new Scene(root);

        // This part remains the same
        backgroundPane.widthProperty().addListener((obs, oldVal, newVal) -> repopulateBackground());
        backgroundPane.heightProperty().addListener((obs, oldVal, newVal) -> repopulateBackground());

        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
        stage.setTitle("Fumble");
        stage.setWidth(900);
        stage.setHeight(600);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * This new method clears and repopulates the background with images.
     * It's called once at the start and every time the window is resized.
     */
    private void repopulateBackground() {
        backgroundPane.getChildren().clear(); // Clear old images
        double currentWidth = backgroundPane.getWidth();
        double currentHeight = backgroundPane.getHeight();

        if (currentWidth <= 0 || currentHeight <= 0) return; // Don't run if the pane has no size yet

        List<Point2D> placedImageCenters = new ArrayList<>();

        for (int i = 0; i < NUM_IMAGES; i++) {
            double finalX, finalY;
            boolean positionIsSafe;
            int placementAttempts = 0;

            do {
                // Generate positions based on the CURRENT window size
                finalX = random.nextDouble() * currentWidth - IMAGE_RADIUS;
                finalY = random.nextDouble() * currentHeight - IMAGE_RADIUS;
                Point2D newCenter = new Point2D(finalX + IMAGE_RADIUS, finalY + IMAGE_RADIUS);
                positionIsSafe = true;

                for (Point2D existingCenter : placedImageCenters) {
                    if (existingCenter.distance(newCenter) < IMAGE_RADIUS * 2) {
                        positionIsSafe = false;
                        break;
                    }
                }
                placementAttempts++;
            } while (!positionIsSafe && placementAttempts < 100);

            if (positionIsSafe) {
                String imagePath = "assets/p" + (random.nextInt(21) + 1) + ".jpg";
                ImageView circularImage = createCircularImage(imagePath, IMAGE_RADIUS);
                circularImage.setLayoutX(finalX);
                circularImage.setLayoutY(finalY);

                placedImageCenters.add(new Point2D(finalX + IMAGE_RADIUS, finalY + IMAGE_RADIUS));

                circularImage.setTranslateY(- (currentHeight) ); // Start above the current screen height
                backgroundPane.getChildren().add(circularImage);

                TranslateTransition transition = new TranslateTransition(Duration.seconds(1.5), circularImage);
                transition.setToY(0);
                transition.setInterpolator(Interpolator.EASE_OUT);
                transition.setDelay(Duration.millis(random.nextInt(2000)));
                transition.play();
            }
        }
    }

    // This helper method is unchanged
    private ImageView createCircularImage(String resourceName, double radius) {
        try {
            Image image = new Image(getClass().getResourceAsStream(resourceName));
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(radius * 2);
            imageView.setFitHeight(radius * 2);
            Circle clip = new Circle(radius);
            clip.setCenterX(radius);
            clip.setCenterY(radius);
            imageView.setClip(clip);
            return imageView;
        } catch (Exception e) {
            System.err.println("Could not load image: " + resourceName);
            Circle placeholder = new Circle(radius, Color.GRAY);
            return new ImageView(placeholder.snapshot(null, null));
        }
    }

    public static void main(String[] args) {
        launch();
    }
}