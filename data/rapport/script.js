document.addEventListener('DOMContentLoaded', () => {
    const bouton = document.getElementById('export2PDF'); // stocker le bouton d'export dans la variable bouton 

    bouton.addEventListener('click', () =>{
        
        bouton.classList.add('no-print'); // Ne pas afficher le bouton dans le pdf

        html2pdf()
            .set({
                margin: 10,
                filename: 'page-complete.pdf',
                image: { type: 'jpeg', quality: 0.98 },
                html2canvas: { scale: 2 },
                jsPDF: { unit: 'mm', format: 'a4', orientation: 'portrait' }
            })
            .from(document.body)
            .save()
    })
})