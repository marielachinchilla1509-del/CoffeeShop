/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.entity;

/**
 * Represents a table service sale in the point of sale system.
 * This class extends Sale and is used for orders that are consumed
 * on-site, including table reservation information.
 *
 * @author hp
 */
public class Table extends Sale {

    /** Indicates whether the table is reserved */
    private boolean reserveTable;

    /** Collection of tables associated with the sale */
    private Table[] tables;

    /**
     * Creates a new Table sale with reservation information
     * and associated tables.
     *
     * @param reserveTable indicates if the table is reserved
     * @param tables array of tables related to the sale
     */
    public Table(boolean reserveTable, Table[] tables) {
        this.reserveTable = reserveTable;
        this.tables = tables;
    }

    /**
     * Indicates whether the table is reserved.
     *
     * @return true if the table is reserved, false otherwise
     */
    public boolean isReserveTable() {
        return reserveTable;
    }

    /**
     * Sets the reservation status of the table.
     *
     * @param reserveTable reservation status to be assigned
     */
    public void setReserveTable(boolean reserveTable) {
        this.reserveTable = reserveTable;
    }

    /**
     * Returns the tables associated with the sale.
     *
     * @return array of tables
     */
    public Table[] getTables() {
        return tables;
    }

    /**
     * Sets the tables associated with the sale.
     *
     * @param tables array of tables to be assigned
     */
    public void setTables(Table[] tables) {
        this.tables = tables;
    }

    /**
     * Returns a string representation of the table sale.
     *
     * @return table sale information as a string
     */
    @Override
    public String toString() {
        return "Table{" + "reserveTable=" + reserveTable + ", tables=" + tables
                + '}';
    }
}