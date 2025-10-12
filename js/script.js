(function($){

    var modal = $("#modal-formulario");
    var formulario = $("#form-pelicula")[0],
        inputs = $("#form-pelicula input");
    var editar = false, crear = false;
    var id = 0, action = null;

    $("#btnAdd").on('click', function(){
        crear = true;
        modal.modal('show');
    });

    $(".btnAction").on('click', function(){
        id = $(this).data("id"); 
        action = $(this).data("action");

        console.log("ID: " + id);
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
                } else if (result.isDenied) {
                    Swal.fire("No se eliminó la película", "", "info");
                }
            });
        }

    });

    modal.on('shown.bs.modal', function(){
        if(action != null){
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
        }else{
            console.log("Se creará la película.");
        }
        
        $("#btnCerrar").on('click', function(){
            inputs.prop('disabled', false);
            $("#btnGuardar").attr('disabled', false);
            modal.modal("hide");
        });

        $("#btnGuardar").on('click', function(){
            var formData = new FormData(formulario);
            var json = {};
            formData.forEach((value, key) => {
                json[key] = value;
            });
            json.id = id;
            json.action = crear == false ? 'update' : 'create';
            let mensaje = crear == false ? '¡Se ha editado la película!' : '¡Se ha creado la película!';
            $.ajax({
                url: window.location.pathname,
                method : 'post',
                data : json,
                success: function(r){
                    if(r.success){   
                        Swal.fire({
                            icon: "success",
                            title: mensaje,
                            confirmButtonText: "Ok",
                            }).then((result) => {
                            
                            if (result.isConfirmed) {
                                window.location.reload();                                
                            } 
                        });
                    }else{
                        console.log("quien sabe bro");
                        //alert("no se editó");
                    }
                },
                error: function(){}
            });
            console.log("Se enviará el formulario.");
            modal.modal("hide");
        });
    });

    modal.on('hide.bs.modal', function(){
        inputs.prop('disabled', false);
        $("#btnGuardar").attr('disabled', false);
        
        $("#iTitulo").val("");
        $("#iFormato").val("");
        $("#iGenero").val("");
        $("#iYear").val("");
        $("#iPlataforma").val("");
        action = null;
        editar = false;
        crear = false;
    });

})(jQuery);