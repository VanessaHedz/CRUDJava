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
            $("#btnGuardar").attr('disabled', false);
        }else{
            inputs.prop('disabled', true);
            $("#btnGuardar").attr('disabled', true);
        }

        $("#btnCerrar").on('click', function(){
            modal.modal("hide");
        });

        $("#btnGuardar").on('click', function(){

            var data = JSON.stringify(formToJSON(formulario));
            data.append("action", action);

            console.log(data);

            $.ajax({
                url: window.location.pathname,
                method : 'post',
                data : data,
                success: function(){
                    console.log("¡Se editó!");
                },
                error: function(){}

            });

            console.log("Se enviará el formulario.");
            modal.modal("hide");
        });


    });

    modal.on('hide.bs.modal', function(){
        $("#iTitulo").val("");
        $("#iFormato").val("");
        $("#iGenero").val("");
        $("#iYear").val("");
        $("#iPlataforma").val("");
    });

})(jQuery);