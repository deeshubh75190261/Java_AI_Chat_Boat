package com.credentek.chatboat.dao;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;

public class FilePic {
    public static void main(String[] args) {
        String inputFilePath = "/home/credentek/Downloads/file_example_TIFF_1MB.tiff";
        String outputFilePath = "/home/credentek/Downloads/compressed_output.tiff";

        try {
            // Register TwelveMonkeys TIFF reader/writer
            ImageIO.scanForPlugins();

            // Read the input TIFF image
            BufferedImage inputImage = ImageIO.read(new File(inputFilePath));

            // Get a TIFF ImageWriter
            ImageWriter writer = ImageIO.getImageWritersByFormatName("tiff").next();

            // Create output file and stream
            File outputFile = new File(outputFilePath);
            ImageOutputStream ios = ImageIO.createImageOutputStream(outputFile);
            writer.setOutput(ios);

            // Set compression parameters
            ImageWriteParam param = writer.getDefaultWriteParam();
            param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
            param.setCompressionType("LZW"); // Use LZW compression
            param.setCompressionQuality(0.4f); // Adjust compression quality to target size

            // Write the compressed image to output file
            writer.write(null, new IIOImage(inputImage, null, null), param);

            // Close streams
            ios.close();
            writer.dispose();

            System.out.println("Image compression completed. Output saved at: " + outputFilePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
