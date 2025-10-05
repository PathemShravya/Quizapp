<%@page language="java" contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="frm"%>
<%@page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Quiz Question Form</title>
</head>
<body>
    <h1 style="text-align:center">QUIZ QUESTIONS</h1>
    
    <frm:form modelAttribute="question" action="${pageContext.request.contextPath}/questions/add" method="post">
        <table align="center" bgcolor="cyan" cellpadding="8">
             <tr>
                <td>quizId:</td>
                <td><frm:input path="quizId"/></td>
            </tr>
        
            <tr>
                <td>Question:</td>
                <td><frm:input path="questiontext"/></td>
            </tr>
            
            <tr>
            
                <td>Option A:</td>
                <td><frm:input path="optionA"/></td>
            </tr>
            <tr>
                <td>Option B:</td>
                <td><frm:input path="optionB"/></td>
            </tr>
            <tr>
                <td>Option C:</td>
                <td><frm:input path="optionC"/></td>
            </tr>
            <tr>
                <td>Option D:</td>
                <td><frm:input path="optionD"/></td>
            </tr>
            <tr>
                <td>Marks:</td>
                <td><frm:input path="marks"/></td>
            </tr>
            <tr>
                <td>Correct Answer (A/B/C/D):</td>
                <td><frm:input path="correctAnswer"/></td>
            </tr>
            <tr>
                <td><input type="submit" value="Submit"></td>
                <td><input type="reset" value="Cancel"></td>
            </tr>
        </table>
    </frm:form>
</body>
</html>

