package roaster.model;

import java.time.LocalDate;

public record Shift(LocalDate date, ShiftType type) {}