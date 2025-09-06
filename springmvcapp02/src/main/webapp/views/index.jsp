<%@page language="java"%>
<html>
<head>
</head>
<body>
<h2>Index Page</h2>
<form action="addStudent" method="post">
	<label for="id">Enter Id :</label>
	<input type="text" id="stid" name="sid"><br>
	
	<label for="name">Enter Name :</label>
	<input type="text" id="stname" name="sname"><br>
	
	<label for="age">Enter age :</label>
	<input type="text" id="atage" name="age"><br>
	
	<input type="submit" value="Submit">
</form>
</body>
</html>