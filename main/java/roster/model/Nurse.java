package roaster.model;

import java.time.LocalDate;
import java.util.Set;

public record Nurse(String id, String name, boolean senior, Set<LocalDate>leave Days){}
