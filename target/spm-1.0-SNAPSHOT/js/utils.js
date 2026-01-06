// 文件大小校验（支持多个页面复用）
function validateFileInput(fileInputId, errorMsgId, submitBtnSelector) {
    const fileInput = document.getElementById(fileInputId);
    const errorMsg = document.getElementById(errorMsgId);
    const submitBtn = document.querySelector(submitBtnSelector);

    if (!fileInput || !errorMsg || !submitBtn) return;

    fileInput.addEventListener('change', function () {
        const file = this.files[0];
        const maxSize = 100 * 1024 * 1024; // 100 MB

        if (file && file.size > maxSize) {
            errorMsg.textContent = '❌ 文件大小超过 100MB';
            errorMsg.style.color = 'red';
            submitBtn.disabled = true;
        } else {
            errorMsg.textContent = '';
            submitBtn.disabled = false;
        }
    });
}