document.addEventListener('DOMContentLoaded', function() {
    document.querySelectorAll('.cancel-btn').forEach(button => {
        button.addEventListener('click', () => {
            const appointmentId = button.getAttribute('data-id');

            fetch(window.contextPath + '/appointments/cancel', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded'
                },
                body: 'id=' + appointmentId
            })
                .then(response => response.json())
                .then(data => {
                    if(data.success) {
                        const row = document.getElementById('app-' + appointmentId);
                        row.querySelector('.status').innerText = 'Отменена';
                        button.remove();
                    } else {
                        alert('Ошибка: ' + data.message);
                    }
                })
                .catch(err => {
                    alert('Ошибка при отмене записи');
                    console.error(err);
                });
        });
    });
});
