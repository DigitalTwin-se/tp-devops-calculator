package com.eniso.hello_world.presentation;

import com.eniso.hello_world.enumeration.MathematicalOperations;
import com.eniso.hello_world.service.CalculatorService;
import javax.faces.bean.ManagedBean;

/**
 * Contrôleur JSF pour gérer les opérations de calcul.
 * Fournit un modèle pour la saisie des valeurs et l'exécution des opérations.
 *
 * La classe n'est pas destinée à être étendue.
 *
 * @author Houssem
 */
@ManagedBean
public final class CalculatorCtrl {

    /** Modèle contenant les valeurs saisies et le résultat. */
    private final Model model = new Model();

    /** Service de calcul pour effectuer les opérations. */
    private final CalculatorService service = new CalculatorService();

    /**
     * Retourne le modèle contenant les valeurs et le résultat.
     *
     * @return le modèle de saisie
     */
    public Model getModel() {
        return model;
    }

    /**
     * Effectue le calcul en fonction des valeurs et de l'opérateur sélectionné
     * dans le modèle, et stocke le résultat dans le modèle.
     */
    public void result() {
        model.setResult(
                service.result(model.getA(), model.getB(), model.getOperator())
        );
    }

    /**
     * Retourne toutes les opérations disponibles pour le calcul.
     *
     * @return tableau des opérations
     */
    public MathematicalOperations[] getOperations() {
        return MathematicalOperations.values();
    }

    /**
     * Modèle interne pour contenir les valeurs saisies et le résultat.
     * Cette classe n'est pas destinée à être étendue.
     */
    public final class Model {

        /** Valeur A saisie par l'utilisateur. */
        private int a;

        /** Valeur B saisie par l'utilisateur. */
        private int b;

        /** Opérateur sélectionné pour le calcul. */
        private MathematicalOperations operator;

        /** Résultat du calcul. */
        private String result;

        /**
         * Retourne l'opérateur sélectionné.
         *
         * @return l'opérateur
         */
        public MathematicalOperations getOperator() {
            return operator;
        }

        /**
         * Définit l'opérateur sélectionné.
         *
         * @param valueOperator l'opérateur à définir
         */
        public void setOperator(final MathematicalOperations valueOperator) {
            this.operator = valueOperator;
        }

        /**
         * Retourne la valeur A saisie.
         *
         * @return la valeur A
         */
        public int getA() {
            return a;
        }

        /**
         * Définit la valeur A saisie.
         *
         * @param valueA la valeur A
         */
        public void setA(final int valueA) {
            this.a = valueA;
        }

        /**
         * Retourne la valeur B saisie.
         *
         * @return la valeur B
         */
        public int getB() {
            return b;
        }

        /**
         * Définit la valeur B saisie.
         *
         * @param valueB la valeur B
         */
        public void setB(final int valueB) {
            this.b = valueB;
        }

        /**
         * Retourne le résultat du calcul.
         *
         * @return le résultat
         */
        public String getResult() {
            return result;
        }

        /**
         * Définit le résultat du calcul.
         *
         * @param valueResult le résultat
         */
        public void setResult(final String valueResult) {
            this.result = valueResult;
        }
    }
}
