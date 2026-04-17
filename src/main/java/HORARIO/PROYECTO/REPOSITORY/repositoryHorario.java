package HORARIO.PROYECTO.REPOSITORY;

public class repositoryHorario {
// ScheduleRepository.js
class ScheduleRepository {
    constructor() {
        this.schedules = []; // Simulación de DB
    }

    findAll() {
        return this.schedules;
    }

    findById(id) {
        return this.schedules.find(s => s.id === id);
    }

    findByUserId(userId) {
        return this.schedules.filter(s => s.userId == userId);
    }

    save(schedule) {
        this.schedules.push(schedule);
        return schedule;
    }
}
module.exports = new ScheduleRepository();
}
