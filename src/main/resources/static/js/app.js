// Toggle password visibility
function togglePassword(fieldId, btn) {
    const input = document.getElementById(fieldId);
    const span = btn.querySelector('span');
    if (input.type === 'password') {
        input.type = 'text';
        span.textContent = 'Hide';
    } else {
        input.type = 'password';
        span.textContent = 'Show';
    }
}

// Auto-dismiss alerts after 5s
document.addEventListener('DOMContentLoaded', () => {
    const alerts = document.querySelectorAll('.alert');
    alerts.forEach(alert => {
        setTimeout(() => {
            alert.style.transition = 'opacity 0.5s';
            alert.style.opacity = '0';
            setTimeout(() => alert.remove(), 500);
        }, 5000);
    });

    // Animate progress bar on load
    const progressFill = document.querySelector('.progress-fill');
    if (progressFill) {
        const targetWidth = progressFill.style.width;
        progressFill.style.width = '0%';
        setTimeout(() => { progressFill.style.width = targetWidth; }, 100);
    }

    // Animate stat values
    document.querySelectorAll('.stat-value').forEach(el => {
        el.style.opacity = '0';
        el.style.transform = 'translateY(10px)';
        el.style.transition = 'all 0.4s ease';
        setTimeout(() => {
            el.style.opacity = '1';
            el.style.transform = 'translateY(0)';
        }, 150);
    });
});
