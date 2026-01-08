<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<title>Add book</title>
</head>
<body>
<h2>Add new Book</h2>

<form action="${pageContext.request.contextPath}/ui/books" method="post">

<label>Title:</label>
<input type="text" name="title" required />
<br/><br/>


<label>Authors:</label><br/>
<c:forEach var="author" items="${authors}">
<input type="checkbox" name="authorIds" value="${author.id}"/> ${author.name}<br/>

</c:forEach>
<br/>
<button type="submit">Save</button>

</form>

<br/>
</body>
</html>
