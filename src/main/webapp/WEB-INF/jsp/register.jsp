<!DOCTYPE html>
<html>
<head>
    <title>Register</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<h2>Register</h2>

<form id="registerForm">
    <input type="text" id="name" placeholder="Name" required><br>
    <input type="email" id="email" placeholder="Email" required><br>
    <input type="password" id="password" placeholder="Password" required><br>

    <select id="role">
        <option value="USER">User</option>
        <option value="RECRUITER">Recruiter</option>
    </select><br>

    <button type="submit">Register</button>
</form>

<p id="msg"></p>

<a href="/login">Go to Login</a>

<script src="/js/register.js"></script>
</body>
</html>