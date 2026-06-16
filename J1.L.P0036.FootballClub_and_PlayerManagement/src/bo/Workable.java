/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package bo;

import java.util.List;



public interface Workable<T> {

    List<T> getAll();

    boolean isSaved();

    void setSaved(boolean status);

    boolean add(T x) throws Exception;

    T searchById(String id);

    String getTable(List<T> list);

    void saveToFile() throws Exception;

    void readFromFile() throws Exception;
}
