package com.codigo.semana7.application.service;

import com.codigo.semana7.domain.model.Persona;
import com.codigo.semana7.domain.ports.in.PersonaIn;

import java.util.Optional;

public class PersonaService implements PersonaIn { //jalar los datos que estan llegando desde el controlador

    private final PersonaIn personaIn; //va a trabajar con los controladores

    public PersonaService(PersonaIn personaIn) {
        this.personaIn = personaIn;
    }

    @Override
    public Persona crearPersona(Persona persona) {
        return personaIn.crearPersona(persona);
    }

    @Override
    public Optional<Persona> getPersona(Long id) {
        return personaIn.getPersona(id);
    }

    @Override
    public Optional<Persona> actualizaPersona(Long id, Persona persona) {
        return personaIn.actualizaPersona(id,persona);
    }

    @Override
    public boolean borrarPersona(Long id) {
        return personaIn.borrarPersona(id);
    }
}
