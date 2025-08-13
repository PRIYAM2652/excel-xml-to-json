document.getElementById('uploadType').addEventListener('change', function () {
  const page = this.value;
  if (page) {
    window.location.href = page;
  }
});
