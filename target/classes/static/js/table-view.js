document.addEventListener("DOMContentLoaded", function () {
  const jsonData = JSON.parse(localStorage.getItem("uploadedData"));
  const container = document.getElementById("tableContainer");

  if (!jsonData || jsonData.length === 0) {
    container.innerHTML = '<div class="alert alert-warning">⚠ No data found. Please upload a file first.</div>';
    return;
  }

  const table = document.createElement("table");
  table.className = "table table-bordered table-hover table-striped text-center";

  const caption = document.createElement("caption");
  caption.className = "fw-bold fs-4 text-primary mb-2";
  caption.textContent = "✅ Processed Table from Uploaded File";
  table.appendChild(caption);

  const thead = document.createElement("thead");
  thead.innerHTML = `
    <tr class="table-info">
      <th>Name</th>
      <th>Email</th>
      <th>Age</th>
    </tr>`;
  table.appendChild(thead);

  const tbody = document.createElement("tbody");
  jsonData.forEach(person => {
    const row = document.createElement("tr");
    row.innerHTML = `
      <td>${person.name}</td>
      <td><a href="mailto:${person.email}">${person.email}</a></td>
      <td>${person.age}</td>`;
    tbody.appendChild(row);
  });
  table.appendChild(tbody);

  const tfoot = document.createElement("tfoot");
  tfoot.innerHTML = `
    <tr>
      <td colspan="3" class="text-end text-success fw-bold">Total Users: ${jsonData.length}</td>
    </tr>`;
  table.appendChild(tfoot);

  container.appendChild(table);
});
