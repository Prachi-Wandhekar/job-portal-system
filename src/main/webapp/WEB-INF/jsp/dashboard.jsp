<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>

    <!-- CSS -->
    <link rel="stylesheet" href="/css/style.css">
</head>

<body>

<h2>Job Dashboard</h2>

<input type="text" id="searchInput" placeholder="Search job..." onkeyup="searchJobs()">
<br><br>

<table border="1" id="jobTable">
    <thead>
        <tr>
            <th>ID</th>
            <th>Title</th>
            <th>Company</th>
            <th>Location</th>
            <th>Salary</th>
            <th>Action</th>
        </tr>
    </thead>
    <tbody id="jobTableBody"></tbody>
</table>

<a href="/jobs/add">
    
</a>

<!-- JS -->
<script src="/js/dashboard.js"></script>

</body>
</html>