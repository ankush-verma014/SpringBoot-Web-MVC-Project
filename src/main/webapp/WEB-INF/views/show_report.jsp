<%@ page isELIgnored="false"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  
     <h1 style="color: red; text-align: center;"> Actors Report Page</h1>
     <c:choose>
             <c:when test="${!empty listVO }">
                  <table border="1" bgcolor="yellow" align="center">
                     <tr>
                       <th>aid</th>
                       <th>aname</th>
                       <th>addrs</th>
                       <th>category</th>
                       <th>renumeration</th>
                       <th>operation</th>
                     </tr>
                     <c:forEach var="vo" items="${listVO}">
                           <tr>
                               <td>${vo.aid}</td>
                               <td>${vo.aname}</td>
                               <td>${vo.addrs}</td>
                               <td>${vo.category}</td>
                               <td>${vo.renumeration}</td>
                               <td>
                               <a href="edit?no=${vo.aid}"> <img alt="" src="images/edit.jpeg" width="30" height="30"> </a>
                               <a href="delete?no=${vo.aid}" onclick="return confirm('Do you Really want to Delete the Actor?')"> <img alt="" src="images/delete.jpeg" width="30" height="30"> </a>
                               </td>
                           </tr>
                     </c:forEach>
                  </table>
             </c:when>
             
             <c:otherwise>
                <h1 style="color: red; text-align: center;">Record Not Found</h1>
             </c:otherwise>
            
     </c:choose>
     <br><br>
     <h1 style="color: green; text-align: center;">${resultMsg}</h1>
     
     <br><br><br>
     <h1 style="text-align: center; color: green"> <a href="add">Add Actor <img alt="" src="images/add.jpeg" width="80" height="80"> </a></h1>
     <br><br>
     <h1 style="text-align: center; color: green"> <a href="./">Home<img alt="" src="images/home.jpeg" width="80" height="80"> </a></h1>
</body>
</html>