Note:: It is just First commit. Adding more code for completion.


Project Title:: rest-api
This is a Spring Boot REST API application for CRUD operation.


Prerequisites
JAVA8 JRE Command Client, if using windows and CMD.exe for execution of scripts Maven

Getting Started and Installment
To run this project

Copy this project folder in your workspace
Make sure your workspace is JDK/JRE Enabled.
Do maven build
For maven build. a)Go to cmd ->go to folder_name of project. b)Type mvn clean install or mvn install -Dmaven.test.skip=true (It's skip the test folder in build process) c)It will generate the jar file in target folder. note::(Need to set maven home first if installing mvn)
Go to cmd ->folder_name/resources/target.
type java -jar resources-0.0.1-SNAPSHOT.jar note:(Check the execute permission)
Your development server is ready on the console.
Another way to generate jar. a)import project in IDE b)right click on projet->Run as->maven clean ->maven build c)Now jar is generated in target folder
Repeat rule number 5


Deployment
To deploy the project on the production, Follow same run rules mentioned above.

API Description


Method Type:: POST

REQUEST PAYLOAD::

{
  "firstName":"Bajirao",
	"lastName":"Vaibhav",
	"age":"29",
	"favouriteColor":"pink",
	 "hobby":[
		 "Chess",
		 "Cricket"
	 ]
}
RESPONSE :: 201 HTTP code for succesful creation. 

2)

Method Type:: GET

RESPONSE

{"id":1
  "firstName":"Bajirao",
	"lastName":"Vaibhav",
	"age":"29",
	"favouriteColor":"pink",
	 "hobby":[
		 "Chess",
		 "Cricket"
	 ]
}
Built With
[CMD] Command Client
Maven - Dependency Management
Versioning
1.0.0

Authors
Vaibhav Pokale