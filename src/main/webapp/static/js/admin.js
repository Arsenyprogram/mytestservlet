document.addEventListener('DOMContentLoaded', function() {
    document.querySelectorAll('.delete-user').forEach(btn => {
        btn.addEventListener('click', function() {
            const tr = btn.closest('tr');
            const userId = tr.getAttribute('data-user-id');

            fetch('/admin/action', {
                method: 'POST',
                headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
                body: 'action=deleteUser&userId=' + userId
            })
                .then(res => res.json())
                .then(data => {
                    if(data.status === 'ok') {
                        tr.remove();
                    } else {
                        alert('Ошибка: ' + data.message);
                    }
                })
                .catch(err => {
                    alert('Ошибка при удалении пользователя');
                    console.error(err);
                });
        });
    });
    document.querySelectorAll('.toggle-verify').forEach(btn => {
        btn.addEventListener('click', function() {
            const tr = btn.closest('tr');
            const psyId = tr.getAttribute('data-psy-id');

            fetch(window.contextPath + '/admin/action', {
                method: 'POST',
                headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
                body: 'action=verifyPsychologist&psychologistId=' + psyId
            })
                .then(res => res.json())
                .then(data => {
                    if(data.status === 'ok') {
                        const verifiedCell = tr.querySelector('td:nth-child(5)');
                        const isVerified = verifiedCell.textContent === 'true';
                        verifiedCell.textContent = (!isVerified).toString();
                        btn.textContent = isVerified ? 'Верифицировать' : 'Снять верификацию';
                    } else {
                        alert('Ошибка: ' + data.message);
                    }
                })
                .catch(err => {
                    alert('Ошибка при изменении верификации психолога');
                    console.error(err);
                });
        });
    });
});
