<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
      <h1 style="text-align:center;">Quiz Questions</h1>

<form action="${pageContext.request.contextPath}/submitQuiz" method="post">
    <c:forEach var="q" items="${questions}">
        <div class="question">
            <p><strong>Q${q.id}:</strong> ${q.questiontext}</p>
            <ul class="options">
                <li><input type="radio" name="q${q.id}" value="A"/> ${q.optionA}</li>
                <li><input type="radio" name="q${q.id}" value="B"/> ${q.optionB}</li>
                <li><input type="radio" name="q${q.id}" value="C"/> ${q.optionC}</li>
                <li><input type="radio" name="q${q.id}" value="D"/> ${q.optionD}</li>
            </ul>
            <p>Marks: ${q.marks}</p>
        </div>
    </c:forEach>

    <div style="text-align:center; margin-top:20px;">
        <input type="submit" value="Submit Quiz"/>
    </div>
</form>
      
       

</body>
</html>