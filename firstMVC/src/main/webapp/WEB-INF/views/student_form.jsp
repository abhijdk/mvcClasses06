<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<html>
<body>


<form:form   action ="processStuForm" modelAttribute="student" >
Student Id:
<form:input path="id"/>
<form:errors path="id"/>
<br>
Name:
<form:input path="name"/>
<form:errors path="name"/>

<input type ="submit" value="submit"/>

</form:form>


</body>
</html>
