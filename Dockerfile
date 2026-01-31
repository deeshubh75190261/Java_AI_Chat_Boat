FROM openjdk:8

# Set the timezone to IST
RUN ln -fs /usr/share/zoneinfo/Asia/Kolkata /etc/localtime && \
    dpkg-reconfigure --frontend noninteractive tzdata

# Copy the JAR file to the container's root directory
COPY ./target/AI_Chat_Boat.jar /AI_Chat_Boat.jar

# Copy the language files to a specific directory in the container
COPY ./Language_Files /Language_Files

# Create a directory for logs
RUN mkdir -p /var/log/myapp

# Set environment variable for log file location
ENV LOG_FILE=/var/log/myapp/application.log

# Run the Java application and redirect output to the log file
ENTRYPOINT ["sh", "-c", "java -jar /AI_Chat_Boat.jar >> $LOG_FILE 2>&1"]