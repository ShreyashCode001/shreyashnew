const form = document.getElementById("doctorForm");
const tableBody = document.querySelector("#doctorTable tbody");

const loadDoctors = async () => {
  const res = await fetch("http://localhost:8080/api/doctors");
  const doctors = await res.json();
  tableBody.innerHTML = "";
  doctors.forEach(d => {
    tableBody.innerHTML += `
      <tr>
        <td>${d.id}</td>
        <td>${d.name}</td>
        <td>${d.specialization}</td>
        <td>${d.email}</td>
        <td>${d.phone}</td>
        <td><button onclick="deleteDoctor(${d.id})">Delete</button></td>
      </tr>`;
  });
};

form.addEventListener("submit", async (e) => {
  e.preventDefault();
  const doctor = {
    name: document.getElementById("name").value,
    specialization: document.getElementById("specialization").value,
    email: document.getElementById("email").value,
    phone: document.getElementById("phone").value
  };
  await fetch("http://localhost:8080/api/doctors", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(doctor)
  });
  loadDoctors();
});

const deleteDoctor = async (id) => {
  await fetch(`http://localhost:8080/api/doctors/${id}`, { method: "DELETE" });
  loadDoctors();
};

loadDoctors();
