toastr.options = {

    closeButton: true,
    progressBar: true,
    newestOnTop: true,
    preventDuplicates: true,

    positionClass: "toast-top-right",

    showDuration: 300,

    hideDuration: 300,

    timeOut: 3000,

    extendedTimeOut: 1000,

    showMethod: "slideDown",

    hideMethod: "fadeOut"

};

function showSuccess(msg){
    toastr.success(msg,"Success");
}

function showError(msg){
    toastr.error(msg,"Error");
}

function showWarning(msg){
    toastr.warning(msg,"Warning");
}

function showInfo(msg){
    toastr.info(msg,"Information");
}