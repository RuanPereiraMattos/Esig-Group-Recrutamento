<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Pessoas</title>
</head>
<body>
	<h2>Pessoas</h2>
	<table border="1" cellpadding="6">
		<tr>
			<th>ID</th>
			<th>Nome</th>
			<th>Cidade</th>
			<th>Email</th>
			<th>CEP</th>
			<th>Endereço</th>
			<th>País</th>
			<th>Usuário</th>
			<th>Telefone</th>
			<th>Nascimento</th>
			<th>Cargo ID</th>
		</tr>
		<c:forEach var="p" items="${pessoas}">
			<tr>
				<td>${p.id}</td>
				<td>${p.nome}</td>
				<td>${p.cidade}</td>
				<td>${p.email}</td>
				<td>${p.cep}</td>
				<td>${p.endereco}</td>
				<td>${p.pais}</td>
				<td>${p.usuario}</td>
				<td>${p.telefone}</td>
				<td>${p.dataNascimento}</td>
				<td>${p.cargoId}</td>
			</tr>
		</c:forEach>
	</table>
	<p>
		<a href="../">Voltar</a>
	</p>
</body>
</html>
