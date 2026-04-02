# Mail_delivery_system
Full-stack Bulk Mail Delivery System built with Spring Boot and React. Supports sending emails to multiple recipients with To, CC, and BCC functionality using Gmail SMTP.


Tech Stack:

Frontend
    React
    Axios

Backend
    Spring Boot
    Java Mail Sender (SMTP)


Backend Setup (Spring Boot)

Navigate to backend folder

    Configure Email in `application.properties`

	spring.mail.username=your_email@gmail.com
	spring.mail.password=your_app_password


Run Backend
    
    mvn spring-boot:run


Frontend Setup(React)
Navigate to frontend folder

Install dependencies
	npm install


Run Frontend
	npm start