document.addEventListener('DOMContentLoaded', function() {
    const avatarForm = document.getElementById('avatarForm');
    if (!avatarForm) return;

    avatarForm.addEventListener('submit', function(e) {
        e.preventDefault();
        const formData = new FormData(this);

        fetch(window.contextPath + '/upload-avatar', { method: 'POST', body: formData })
            .then(response => response.json())
            .then(data => {
                const statusDiv = document.getElementById('uploadStatus');
                if (data.success) {
                    document.getElementById('avatarImg').src = data.avatarPath + '?t=' + new Date().getTime();
                    statusDiv.style.color = 'green';
                    statusDiv.innerText = 'Аватар обновлен!';
                } else {
                    statusDiv.style.color = 'red';
                    statusDiv.innerText = 'Ошибка: ' + data.message;
                }
            })
            .catch(err => {
                const statusDiv = document.getElementById('uploadStatus');
                statusDiv.style.color = 'red';
                statusDiv.innerText = 'Ошибка при загрузке файла';
                console.error(err);
            });
    });
});
