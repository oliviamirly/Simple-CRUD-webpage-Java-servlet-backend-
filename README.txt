Welcome to the Student App!


---------Set Up----------------
Included in this zip is create_studentdb.sql. You must run this script on a local SQL server instance.

You need to configure the DBUtil. Go to StudentApp->src->main->java->org.example.studentapp->util->DBUtil. In lines 11 & 12 make sure that the variables user and password match the username and password you use to access your local MySQL instance (if you do not have a username and/or password, set these strings should be empty).

You need to add a runtime configuration within your Java development environment in order to host the site locally. Using Tomcat 10 or later, add a Tomcat Server Local configuration, and create a StudentApp:war exploded artifact to deploy.