<!DOCTYPE html>
<html>
<head>
    <title>Add Job</title>
</head>
<body>

<h2>Add Job</h2>

<form action="/jobs/save" method="post">
    Title: <input type="text" name="title"><br><br>
    Company: <input type="text" name="company"><br><br>
    Location: <input type="text" name="location"><br><br>
    Salary: <input type="text" name="salary"><br><br>
    Description: <input type="text" name="description"><br><br>

    <button type="submit">Post Job</button>
</form>

</body>
</html>