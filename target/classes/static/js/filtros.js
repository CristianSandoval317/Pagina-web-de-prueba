document.addEventListener('DOMContentLoaded', () => {
    const searchInput = document.getElementById('searchProjects');
    const filterButtons = document.querySelectorAll('.filter-btn');
    const noMessage = document.getElementById('noProjectsMessage');

    function filterProjects() {
        const projectCards = document.querySelectorAll('.project-card'); // obtener dinámicamente
        const searchTerm = searchInput.value.toLowerCase();
        const activeBtn = document.querySelector('.filter-btn.active');
        const activeFilter = activeBtn ? activeBtn.getAttribute('data-filter') : 'all';

        let visibleCount = 0;

        projectCards.forEach(card => {
            const title = card.querySelector('.project-title')?.textContent.toLowerCase() || '';
            const text = card.querySelector('.project-description')?.textContent.toLowerCase() || '';
            const category = card.getAttribute('data-category')?.toLowerCase() || '';

            const matchesSearch = searchTerm === '' || title.includes(searchTerm) || text.includes(searchTerm);
            const matchesFilter = activeFilter === 'all' || category === activeFilter;

            if (matchesSearch && matchesFilter) {
                card.style.display = '';
                visibleCount++;
            } else {
                card.style.display = 'none';
            }
        });

        if (noMessage) {
            noMessage.style.display = visibleCount === 0 ? '' : 'none';
        }
    }

    filterButtons.forEach(btn => {
        btn.addEventListener('click', () => {
            filterButtons.forEach(b => {
                b.classList.remove('active', 'btn-primary');
                b.classList.add('btn-outline-primary');
            });
            btn.classList.add('active');
            btn.classList.remove('btn-outline-primary');
            btn.classList.add('btn-primary');
            filterProjects();
        });
    });

    searchInput.addEventListener('input', filterProjects);

    // Inicializa mostrando todos
    filterProjects();
});