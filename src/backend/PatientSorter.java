package backend;

import java.util.Comparator;

public class PatientSorter {

    // Sort by Name
    public static Comparator<Patient> sortByName = (p1, p2) ->
            p1.getName().compareToIgnoreCase(p2.getName());

    // Sort by Age
    public static Comparator<Patient> sortByAge = (p1, p2) ->
            Integer.compare(p1.getAge(), p2.getAge());

    // Sort by Severity
    public static Comparator<Patient> sortBySeverity = (p1, p2) ->
            Integer.compare(p2.getSeverity(), p1.getSeverity()); // High severity first

    // Sort by Disease Category
    public static Comparator<Patient> sortByDiseaseCategory = (p1, p2) ->
            p1.getDiseaseCategory().compareToIgnoreCase(p2.getDiseaseCategory());
}
