<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page isELIgnored="false" %>
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1 style="color: green; text-align: center;"> Actor Edit Form Page</h1>
   <frm:form method="POST" modelAttribute="actor">
      <table bgcolor="cyan" align="center">
       <tr>
           <td>Actor Id</td>
           <td> <frm:input type="text" path="aid" readonly="true"/> </td>
        </tr>
      
        <tr>
           <td>Actor Name</td>
           <td> <frm:input type="text" path="aname"/> </td>
        </tr>
         <tr>
           <td>Actor Address</td>
           <td> <frm:input type="text" path="addrs"/> </td>
        </tr>
         <tr>
           <td>Actor category</td>
           <td> <frm:input type="text" path="category"/> </td>
        </tr>
         <tr>
           <td>Actor Renumeration</td>
           <td> <frm:input type="text" path="renumeration"/> </td>
        </tr>
        <tr>
          
          <td><input type="submit" value="Edit Actor"> </td>
         <td> <input type="reset" value="cancel"> </td>
          
        </tr>
      </table>
   </frm:form>
</body>
</html>