<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cargos</title>
</head>
<body>
	<h2>Cargos</h2>
	<table border="1" cellpadding="6">
		<tr>
			<th>ID</th>
			<th>Nome</th>
		</tr>
		<c:forEach var="c" items="${cargos}">
			<tr>
				<td>${c.id}</td>
				<td>${c.nome}</td>
			</tr>
		</c:forEach>
	</table>
	<p>
		<a href="../">Voltar</a>
	</p>
</body>
</html>
