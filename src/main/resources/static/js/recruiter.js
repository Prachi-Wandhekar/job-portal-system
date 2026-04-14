// 🔐 protect page
let role = localStorage.getItem("role");

if(role !== "RECRUITER"){
    alert("Access Denied");
    window.location.href = "/login.html";
}

// load jobs
fetch("http://localhost:8080/api/jobs/all")
.then(res => res.json())
.then(data => {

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
                <button onclick="viewApplicants(${job.id})">View</button>
            </td>
        </tr>
        `;

        table.innerHTML += row;
    });
});

// view applicants
function viewApplicants(jobId){

    fetch(`http://localhost:8080/api/apply/job/${jobId}`)
    .then(res => res.json())
    .then(data => {

        let table = document.getElementById("applicantTableBody");
        table.innerHTML = "";

        data.forEach(app => {

            let row = `
            <tr>
                <td>${app.jobId}</td>
                <td>${app.userEmail}</td>
            </tr>
            `;

            table.innerHTML += row;
        });
    });
}