/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.eniso.hello_world.enumeration;

/**
 * Enumération représentant les opérations mathématiques de base.
 * Chaque opération possède un label descriptif.
 *
 * Les opérations disponibles sont :
 * - addition
 * - soustraction
 * - multiplication
 * - division
 *
 * @author Houssem
 */
public enum MathematicalOperations {

    /** Addition de deux nombres. */
    ADDITION("Addition"),

    /** Soustraction de deux nombres. */
    SUBTRACTION("Subtraction"),

    /** Multiplication de deux nombres. */
    MULTIPLICATION("Multiplication"),

    /** Division de deux nombres. */
    DIVISION("Division");

    /** Label descriptif de l'opération. */
    private final String label;

    /**
     * Constructeur de l'énumération.
     *
     * @param lbl Le label descriptif de l'opération
     */
    MathematicalOperations(final String lbl) {
        this.label = lbl;
    }

    /**
     * Retourne le label descriptif de l'opération.
     *
     * @return Le label de l'opération
     */
    public String getLabel() {
        return label;
    }
}



