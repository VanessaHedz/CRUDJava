(function($){

    var modal = $("#modal-formulario");
    var formulario = $("#form-pelicula")
        inputs = $("#form-pelicula input");
    var editar = false;
    var id, action;

    $(".btnAction").on('click', function(){
        id = $(this).data("id"); 
        action = $(this).data("action");

        console.log("Action: " + action);

        if(action == 'read' || action == 'edit'){
            editar = action == 'edit' ? true : false;
            modal.modal("show");            
        }else{
            console.log("se va a eliminar la peli con id: " + id);
        }

    });

    modal.on('shown.bs.modal', function(){
        //Traer toda la info de la película con el id
        $.ajax({
            url : window.location.pathname,
            data:{
                id : id,
                action : action
            },
            method : 'post',
            dataType : 'json',
            success: function(r){
                
                $("#iTitulo").val(r.titulo);
                $("#iFormato").val(r.tipo);
                $("#iGenero").val(r.genero);
                $("#iYear").val(r.anio);
                $("#iPlataforma").val(r.plataforma);
                
            },
            error: function(){}
        });

        if(editar){
            inputs.prop('disabled', false);
        }else{
            inputs.prop('disabled', true);
        }

        $("#btnCerrar").on('click', function(){
            modal.modal("hide");
        });

        $("#btnGuardar").on('click', function(){
            modal.modal("hide");
        });


    });

    modal.on('hide.bs.modal', function(){
        console.log("BBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBB");
    });

})(jQuery);