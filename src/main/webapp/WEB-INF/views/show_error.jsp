<%@ page isELIgnored="false"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Show Error</title>
</head>
<body>
  
     <h1 style="color: red; text-align: center;">Error Page</h1>
    <br><br>
    <b> <center> ${errorMsg}</center> </b>
    <br><br>
    
    <h1 style="color: green; text-align: center;"> <a href="./"> <img alt="" src="images/home.jpeg" height="80" width="80"> home</a> </h1>
    
</body>
</html>