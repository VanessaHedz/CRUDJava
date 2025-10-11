<div class="modal" id="modal-formulario" tabindex="-1" role="dialog" data-bs-backdrop="static" 
     data-bs-keyboard="false">
  <div class="modal-dialog" role="document">
    <div class="modal-content">
      <div class="modal-header">
        <h5 class="modal-title">Modal title</h5>
      </div>
      <div class="modal-body">
        <form id="form-pelicula">
            
            <!-- Título -->
            <div class="input-group mb-3">
                <div class="input-group-prepend">
                    <span style="width: 100px;" class="input-group-text">T&iacute;tulo</span>
                </div>
                <input type="text" id="iTitulo" name="titulo" class="form-control" placeholder="T&iacute;tulo" >
            </div>

            <!-- Formato -->
            <div class="input-group mb-3">
                <div class="input-group-prepend">
                    <span style="width: 100px;" class="input-group-text">Formato</span>
                </div>
                <input type="text" id="iFormato" name="formato" class="form-control" placeholder="Formato" >
            </div>

            <!-- Género -->
            <div class="input-group mb-3">
                <div class="input-group-prepend">
                    <span style="width: 100px;" class="input-group-text">G&eacute;nero</span>
                </div>
                <input type="text" id="iGenero" name="genero" class="form-control" placeholder="G&eacute;nero" >
            </div>

            <!-- Año -->
            <div class="input-group mb-3">
                <div class="input-group-prepend">
                    <span style="width: 100px;" class="input-group-text">A&ntilde;o</span>
                </div>
                <input type="text" id="iYear" name="anio" class="form-control" placeholder="A&ntilde;o" >
            </div>

            <!-- Plataforma -->
            <div class="input-group mb-3">
                <div class="input-group-prepend">
                    <span style="width: 100px;" class="input-group-text">Plataforma</span>
                </div>
                <input type="text" id="iPlataforma" name="plataforma" class="form-control" placeholder="Plataforma" >
            </div>

        </form>
      </div>
      <div class="modal-footer">
        <button type="submit" id="btnGuardar" class="btn btn-primary">Guardar</button>
        <button type="button" id="btnCerrar" class="btn btn-secondary" data-dismiss="modal">Cerrar</button>
      </div>
    </div>
  </div>
</div>