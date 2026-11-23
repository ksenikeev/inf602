/**
 * Интерфейс описывает отправку списка победителей
 */
public interface ISendWinners {
    /** обязательный для реализации метод **/
    void send(Animal[] winners);
}
