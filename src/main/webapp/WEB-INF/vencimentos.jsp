<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Vencimentos</title>
</head>
<body>
	<h2>Vencimentos</h2>
	<table border="1" cellpadding="6">
		<tr>
			<th>ID</th>
			<th>Descrição</th>
			<th>Valor</th>
			<th>Tipo</th>
		</tr>
		<c:forEach var="v" items="${vencimentos}">
			<tr>
				<td>${v.id}</td>
				<td>${v.descricao}</td>
				<td>${v.valor}</td>
				<td>${v.tipo}</td>
			</tr>
		</c:forEach>
	</table>
	<p>
		<a href="../">Voltar</a>
	</p>
</body>
</html>
