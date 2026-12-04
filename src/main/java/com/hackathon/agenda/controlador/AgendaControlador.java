package com.hackathon.agenda.controlador;

import com.hackathon.agenda.modelo.Agenda;
import com.hackathon.agenda.modelo.Contacto;
import com.hackathon.agenda.vista.VistaPrueba;

public class AgendaControlador {

    private final Agenda agenda;
    private final VistaPrueba vista;

    public AgendaControlador(VistaPrueba vista) {
        this.agenda = new Agenda();
        this.vista = vista;
        conectarEventos();
        refrescarTabla();
    }

    private void conectarEventos() {
        vista.getBtnGuardar().addActionListener(e -> guardar());
        vista.getBtnEditar().addActionListener(e -> editar());
        vista.getBtnEliminar().addActionListener(e -> eliminar());
        vista.getBtnBuscar().addActionListener(e -> buscar());
        vista.getBtnLimpiar().addActionListener(e -> vista.limpiarFormulario());

        vista.getTablaContactos().getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }
            Contacto c = contactoSeleccionado();
            if (c != null) {
                vista.rellenarFormulario(c.getNombre(), c.getApellido(), c.getTelefono());
            }
        });
    }

    /**Crea un contacto*/
    private void guardar() {
        try {
            Contacto nuevo = new Contacto(
                    textoDeCampo(vista.getTxtNombre().getText()),
                    textoDeCampo(vista.getTxtApellido().getText()),
                    textoDeCampo(vista.getTxtTelefono().getText()));
            agenda.anadirContacto(nuevo);
            refrescarTabla();
            vista.limpiarFormulario();
            vista.mostrarMensajeExito("EL contacto ha sido guardado correctamente");
        } catch (IllegalArgumentException | IllegalStateException e) {
            vista.mostrarMensajeError(e.getMessage());
        }
    }

    private void editar() {
        Contacto seleccionado = contactoSeleccionado();
        if (seleccionado == null) {
            vista.mostrarMensajeError("Selecciona un contacto de la tabla para editarlo");
            return;
        }
        try {
            agenda.modificarTelefono(
                    seleccionado.getNombre(),
                    seleccionado.getApellido(),
                    textoDeCampo(vista.getTxtTelefono().getText()));
            refrescarTabla();
            vista.mostrarMensajeExito("Teléfono actualizado");
        } catch (IllegalArgumentException e) {
            vista.mostrarMensajeError(e.getMessage());
        }
    }

    private void eliminar() {
        Contacto seleccionado = contactoSeleccionado();
        if (seleccionado == null) {
            vista.mostrarMensajeError("Seleccione un contacto de la tabla para eliminarlo");
            return;
        }
        agenda.eliminarContacto(seleccionado);
        refrescarTabla();
        vista.limpiarFormulario();
        vista.mostrarMensajeExito("Contacto eliminado");
    }

    private void buscar() {
        String nombre = textoDeCampo(vista.getTxtNombre().getText());
        String apellido = textoDeCampo(vista.getTxtApellido().getText());
        if (nombre.isEmpty() || apellido.isEmpty()) {
            vista.mostrarMensajeError("Por favor ingrese nombre y apellido para buscar");
            return;
        }
        try {
            String telefono = agenda.buscarContacto(nombre, apellido);
            vista.mostrarMensajeExito("Teléfono de " + nombre + " " + apellido + ": " + telefono);
        } catch (IllegalArgumentException e) {
            vista.mostrarMensajeError(e.getMessage());
        }
    }

    private Contacto contactoSeleccionado() {
        int fila = vista.getFilaSeleccionada();
        if (fila < 0) {
            return null;
        }
        return agenda.listarContactos().get(fila);
    }

    private void refrescarTabla() {
        vista.cargarTabla(agenda.listarContactos());
    }

    private static String textoDeCampo(String texto) {
        return texto == null ? "" : texto.trim();
    }
}