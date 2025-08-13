document.getElementById('excelForm').addEventListener('submit', function (e) {
  e.preventDefault();

  const fileInput = document.getElementById('excelFileInput');
  const viewBtn = document.getElementById('viewBtnContainer');
  const previewBox = document.getElementById('jsonPreview');
  const jsonOutput = document.getElementById('jsonOutput');

  if (!fileInput.files.length) return;

  const formData = new FormData();
  formData.append("file", fileInput.files[0]);

  fetch("http://localhost:9090/api/upload/excel", {
    method: "POST",
    body: formData
  })
    .then(res => res.json())
    .then(data => {
      const jsonData = data.data;
      if (!jsonData || jsonData.length === 0) throw new Error("Empty or invalid JSON");

      localStorage.setItem("uploadedData", JSON.stringify(jsonData));
      jsonOutput.textContent = JSON.stringify(jsonData, null, 2);
      previewBox.style.display = 'block';
      viewBtn.style.display = 'block';
    })
    .catch(err => alert("Upload failed: " + err.message));
});
# IntelliJ
.idea/
*.iml

# Build directories
target/
build/

# Logs
*.log

# OS files
.DS_Store
Thumbs.db
