(function($){

    var modal = $("#modal-formulario");
    var formulario = $("#form-pelicula")[0],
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
            Swal.fire({
                icon: "warning",
                title: "¿Seguro de eliminar la película?",
                showCancelButton: true,
                confirmButtonText: "Eliminar",
                denyButtonText: "No eliminar"
                }).then((result) => {
                if (result.isConfirmed) {
                    
                    $.ajax({
                        url: window.location.pathname,
                        method: 'post',
                        data: {
                            id: id,
                            action: action
                        },
                        success: function(){
                            window.location.reload();
                        },
                        error:function(){}
                    });

                    
                    //window.location.reload();



                } else if (result.isDenied) {
                    Swal.fire("No se eliminó la película", "", "info");
                }
            });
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
            var formData = new FormData(formulario);
            var json = {};
            formData.forEach((value, key) => {
                json[key] = value;
            });
            json.id = id;
            json.action = 'update';
            $.ajax({
                url: window.location.pathname,
                method : 'post',
                data : json,
                success: function(r){
                    if(r.success){   
                        Swal.fire({
                            icon: "success",
                            title: "¡Se ha editado la película!",
                            confirmButtonText: "Ok",
                            }).then((result) => {
                            /* Read more about isConfirmed, isDenied below */
                            if (result.isConfirmed) {
                                window.location.reload();                                
                            } 
                        });
                    }else{
                        alert("no se editó");
                    }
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