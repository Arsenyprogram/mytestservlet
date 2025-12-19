document.addEventListener('DOMContentLoaded', function () {

    const btn = document.getElementById('send-post');
    if (!btn) return;

    btn.addEventListener('click', function () {

        const title = document.getElementById('post-title').value.trim();
        const content = document.getElementById('post-content').value.trim();
        const container = document.getElementById('posts');

        if (!title || !content) {
            alert('Введите заголовок и текст поста');
            return;
        }

        fetch('/posts/create', {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: 'title=' + encodeURIComponent(title) + '&content=' + encodeURIComponent(content)
        })
            .then(() => {
                const post = document.createElement('div');
                post.className = 'post';
                post.innerHTML = `<h3>${title}</h3><p>${content}</p><hr>`;
                container.prepend(post);

                document.getElementById('post-title').value = '';
                document.getElementById('post-content').value = '';
            })
            .catch(err => {
                alert('Ошибка публикации поста');
                console.error(err);
            });
    });

});
