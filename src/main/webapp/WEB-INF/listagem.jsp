<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Listagem de Salários</title>
</head>
<body>
	<h2>Salários Consolidados</h2>

	<form action="calcular" method="post">
		<button type="submit">Calcular / Recalcular Salários</button>
	</form>

	<p>
		<a href="../">Voltar</a>
	</p>

	<c:choose>
		<c:when test="${empty consolidado}">
			<p>Nenhum registro em Salario_Pessoa_Consolidado.</p>
		</c:when>
		<c:otherwise>
			<table border="1" cellpadding="6">
				<tr>
					<th>Pessoa ID</th>
					<th>Nome</th>
					<th>Cargo</th>
					<th>Salário</th>
				</tr>
				<c:forEach var="s" items="${consolidado}">
					<tr>
						<td>${s.pessoaId}</td>
						<td>${s.nomePessoa}</td>
						<td>${s.nomeCargo}</td>
						<td>${s.salario}</td>
					</tr>
				</c:forEach>
			</table>
		</c:otherwise>
	</c:choose>

</body>
</html>
