package com.credentek.chatboat.dao;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.image.RescaleOp;
import java.io.File;
import java.io.IOException;

public class TiffCompressor {
    public static void main(String[] args) {
        String inputFilePath = "/home/credentek/Downloads/compressed_output_om.tiff";
        String outputFilePath = "/home/credentek/Downloads/compressed_output_om_1.tiff";

        try {
            // Read the input TIFF image
            BufferedImage inputImage = ImageIO.read(new File(inputFilePath));

            // Resize image to reduce file size
            BufferedImage resizedImage = resizeImage(inputImage, 800, 600); // Adjust dimensions as needed

            // Get a TIFF ImageWriter
            ImageWriter writer = ImageIO.getImageWritersByFormatName("tiff").next();

            // Create output file and stream
            File outputFile = new File(outputFilePath);
            ImageOutputStream ios = ImageIO.createImageOutputStream(outputFile);
            writer.setOutput(ios);

            // Set compression parameters
            ImageWriteParam param = writer.getDefaultWriteParam();
            param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
            param.setCompressionType("PackBits"); // Use PackBits or another compression type

            // Write the compressed image to output file
            writer.write(null, new IIOImage(resizedImage, null, null), param);

            // Close streams
            ios.close();
            writer.dispose();

            System.out.println("Image compression completed. Output saved at: " + outputFilePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static BufferedImage resizeImage(BufferedImage originalImage, int targetWidth, int targetHeight) {
        BufferedImage resizedImage = new BufferedImage(targetWidth, targetHeight, originalImage.getType());
        Graphics2D g2d = resizedImage.createGraphics();
        g2d.drawImage(originalImage, 0, 0, targetWidth, targetHeight, null);
        g2d.dispose();
        return resizedImage;
    }
}
