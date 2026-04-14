console.log("JS Loaded");

let allJobs = [];

// Load Jobs
fetch("http://localhost:8080/api/jobs/all")
.then(res => res.json())
.then(data => {
    allJobs = data;
    displayJobs(data);
});

// Display Jobs
function displayJobs(data) {

    let table = document.getElementById("jobTableBody");
    table.innerHTML = "";

    data.forEach(job => {
        let row = `
        <tr>
            <td>${job.id}</td>
            <td>${job.title}</td>
            <td>${job.company}</td>
            <td>${job.location}</td>
            <td>${job.salary}</td>
            <td>
                <button onclick="applyJob(${job.id})">Apply</button>
            </td>
        </tr>
        `;
        table.innerHTML += row;
    });
}

// Search Function
function searchJobs() {

    let input = document.getElementById("searchInput").value.toLowerCase();

    let filtered = allJobs.filter(job =>
        job.title.toLowerCase().includes(input) ||
        job.company.toLowerCase().includes(input)
    );

    displayJobs(filtered);
}

// Apply Job
function applyJob(jobId) {

    let userEmail = "user@gmail.com";

    fetch("http://localhost:8080/api/apply/add", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            jobId: jobId,
            userEmail: userEmail
        })
    })
    .then(res => res.text())
    .then(message => {
        alert(message);
    });
	
	let role = localStorage.getItem("role");

	let button = (role === "USER")
	    ? `<button onclick="applyJob(${job.id})">Apply</button>`
	    : '';
}