package com.ismailov.cursach.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.ismailov.cursach.dto.request.*;
import com.ismailov.cursach.dto.response.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.util.List;

public class ClientApp extends JFrame {

    private static final String BASE = "http://localhost:8080/api";
    private final HttpClient http = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());

    public ClientApp() {
        setTitle("Железнодорожные перевозки (Клиент)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Станции", stationPanel());
        tabs.addTab("Маршруты", routePanel());
        tabs.addTab("Поезда", trainPanel());
        tabs.addTab("Расписание", schedulePanel());
        tabs.addTab("Билеты", ticketPanel());
        add(tabs);
    }

    // ===================== Панели =====================

    private JPanel stationPanel() {
        String[] cols = {"ID", "Название", "Город"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton add = new JButton("Добавить");
        JButton edit = new JButton("Редактировать");
        JButton del = new JButton("Удалить");
        JButton refresh = new JButton("Обновить");
        buttons.add(add); buttons.add(edit); buttons.add(del); buttons.add(refresh);
        panel.add(buttons, BorderLayout.SOUTH);

        Runnable load = () -> {
            try {
                List<StationResponse> list = getList(BASE + "/stations", new TypeReference<>() {});
                model.setRowCount(0);
                for (StationResponse s : list) {
                    model.addRow(new Object[]{s.getId(), s.getName(), s.getCity()});
                }
            } catch (Exception ex) { error(ex); }
        };

        refresh.addActionListener(e -> load.run());
        add.addActionListener(e -> {
            JTextField name = new JTextField();
            JTextField city = new JTextField();
            if (form("Станция", new String[]{"Название", "Город"}, new JComponent[]{name, city})) {
                try {
                    StationRequest req = new StationRequest();
                    req.setName(name.getText());
                    req.setCity(city.getText());
                    post(BASE + "/stations", req);
                    load.run();
                } catch (Exception ex) { error(ex); }
            }
        });
        edit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { info("Выберите строку"); return; }
            Long id = ((Number) model.getValueAt(row, 0)).longValue();
            JTextField name = new JTextField((String) model.getValueAt(row, 1));
            JTextField city = new JTextField((String) model.getValueAt(row, 2));
            if (form("Изменить станцию", new String[]{"Название", "Город"}, new JComponent[]{name, city})) {
                try {
                    StationRequest req = new StationRequest();
                    req.setName(name.getText());
                    req.setCity(city.getText());
                    put(BASE + "/stations/" + id, req);
                    load.run();
                } catch (Exception ex) { error(ex); }
            }
        });
        del.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { info("Выберите строку"); return; }
            Long id = ((Number) model.getValueAt(row, 0)).longValue();
            try {
                delete(BASE + "/stations/" + id);
                load.run();
            } catch (Exception ex) { error(ex); }
        });

        load.run();
        return panel;
    }

    private JPanel trainPanel() {
        String[] cols = {"ID", "Номер", "Тип", "Вместимость"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton add = new JButton("Добавить");
        JButton edit = new JButton("Редактировать");
        JButton del = new JButton("Удалить");
        JButton refresh = new JButton("Обновить");
        buttons.add(add); buttons.add(edit); buttons.add(del); buttons.add(refresh);
        panel.add(buttons, BorderLayout.SOUTH);

        Runnable load = () -> {
            try {
                List<TrainResponse> list = getList(BASE + "/trains", new TypeReference<>() {});
                model.setRowCount(0);
                for (TrainResponse t : list) {
                    model.addRow(new Object[]{t.getId(), t.getTrainNumber(), t.getTrainType(), t.getCapacity()});
                }
            } catch (Exception ex) { error(ex); }
        };

        refresh.addActionListener(e -> load.run());
        add.addActionListener(e -> {
            JTextField num = new JTextField();
            JTextField type = new JTextField();
            JTextField cap = new JTextField();
            if (form("Поезд", new String[]{"Номер", "Тип", "Вместимость"}, new JComponent[]{num, type, cap})) {
                try {
                    TrainRequest req = new TrainRequest();
                    req.setTrainNumber(num.getText());
                    req.setTrainType(type.getText());
                    req.setCapacity(Integer.parseInt(cap.getText()));
                    post(BASE + "/trains", req);
                    load.run();
                } catch (Exception ex) { error(ex); }
            }
        });
        edit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { info("Выберите строку"); return; }
            Long id = ((Number) model.getValueAt(row, 0)).longValue();
            JTextField num = new JTextField((String) model.getValueAt(row, 1));
            JTextField type = new JTextField((String) model.getValueAt(row, 2));
            JTextField cap = new JTextField(String.valueOf(model.getValueAt(row, 3)));
            if (form("Изменить поезд", new String[]{"Номер", "Тип", "Вместимость"}, new JComponent[]{num, type, cap})) {
                try {
                    TrainRequest req = new TrainRequest();
                    req.setTrainNumber(num.getText());
                    req.setTrainType(type.getText());
                    req.setCapacity(Integer.parseInt(cap.getText()));
                    put(BASE + "/trains/" + id, req);
                    load.run();
                } catch (Exception ex) { error(ex); }
            }
        });
        del.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { info("Выберите строку"); return; }
            Long id = ((Number) model.getValueAt(row, 0)).longValue();
            try {
                delete(BASE + "/trains/" + id);
                load.run();
            } catch (Exception ex) { error(ex); }
        });

        load.run();
        return panel;
    }

    private JPanel routePanel() {
        String[] cols = {"ID", "Отправление", "Прибытие", "Дистанция (км)"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton add = new JButton("Добавить");
        JButton edit = new JButton("Редактировать");
        JButton del = new JButton("Удалить");
        JButton refresh = new JButton("Обновить");
        buttons.add(add); buttons.add(edit); buttons.add(del); buttons.add(refresh);
        panel.add(buttons, BorderLayout.SOUTH);

        Runnable load = () -> {
            try {
                List<RouteResponse> list = getList(BASE + "/routes", new TypeReference<>() {});
                model.setRowCount(0);
                for (RouteResponse r : list) {
                    model.addRow(new Object[]{
                            r.getId(),
                            r.getDepartureStation().getName(),
                            r.getArrivalStation().getName(),
                            r.getDistanceKm()
                    });
                }
            } catch (Exception ex) { error(ex); }
        };

        refresh.addActionListener(e -> load.run());
        add.addActionListener(e -> {
            JComboBox<StationResponse> dep = stationCombo();
            JComboBox<StationResponse> arr = stationCombo();
            JTextField dist = new JTextField();
            if (form("Маршрут", new String[]{"Отправление", "Прибытие", "Дистанция"}, new JComponent[]{dep, arr, dist})) {
                try {
                    RouteRequest req = new RouteRequest();
                    req.setDepartureStationId(((StationResponse) dep.getSelectedItem()).getId());
                    req.setArrivalStationId(((StationResponse) arr.getSelectedItem()).getId());
                    req.setDistanceKm(Double.parseDouble(dist.getText()));
                    post(BASE + "/routes", req);
                    load.run();
                } catch (Exception ex) { error(ex); }
            }
        });
        edit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { info("Выберите строку"); return; }
            Long id = ((Number) model.getValueAt(row, 0)).longValue();
            try {
                RouteResponse current = get(BASE + "/routes/" + id, RouteResponse.class);
                JComboBox<StationResponse> dep = stationCombo();
                JComboBox<StationResponse> arr = stationCombo();
                selectStation(dep, current.getDepartureStation().getId());
                selectStation(arr, current.getArrivalStation().getId());
                JTextField dist = new JTextField(String.valueOf(current.getDistanceKm()));
                if (form("Изменить маршрут", new String[]{"Отправление", "Прибытие", "Дистанция"}, new JComponent[]{dep, arr, dist})) {
                    RouteRequest req = new RouteRequest();
                    req.setDepartureStationId(((StationResponse) dep.getSelectedItem()).getId());
                    req.setArrivalStationId(((StationResponse) arr.getSelectedItem()).getId());
                    req.setDistanceKm(Double.parseDouble(dist.getText()));
                    put(BASE + "/routes/" + id, req);
                    load.run();
                }
            } catch (Exception ex) { error(ex); }
        });
        del.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { info("Выберите строку"); return; }
            Long id = ((Number) model.getValueAt(row, 0)).longValue();
            try {
                delete(BASE + "/routes/" + id);
                load.run();
            } catch (Exception ex) { error(ex); }
        });

        load.run();
        return panel;
    }

    private JPanel schedulePanel() {
        String[] cols = {"ID", "Поезд", "Маршрут", "Отправление", "Прибытие"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton add = new JButton("Добавить");
        JButton edit = new JButton("Редактировать");
        JButton del = new JButton("Удалить");
        JButton refresh = new JButton("Обновить");
        buttons.add(add); buttons.add(edit); buttons.add(del); buttons.add(refresh);
        panel.add(buttons, BorderLayout.SOUTH);

        Runnable load = () -> {
            try {
                List<ScheduleResponse> list = getList(BASE + "/schedules", new TypeReference<>() {});
                model.setRowCount(0);
                for (ScheduleResponse s : list) {
                    model.addRow(new Object[]{
                            s.getId(),
                            s.getTrain().getTrainNumber(),
                            s.getRoute().getDepartureStation().getName() + " → " + s.getRoute().getArrivalStation().getName(),
                            s.getDepartureTime().toString(),
                            s.getArrivalTime().toString()
                    });
                }
            } catch (Exception ex) { error(ex); }
        };

        refresh.addActionListener(e -> load.run());
        add.addActionListener(e -> {
            JComboBox<TrainResponse> train = trainCombo();
            JComboBox<RouteResponse> route = routeCombo();
            JTextField dep = new JTextField("2026-12-21T10:00");
            JTextField arr = new JTextField("2026-12-21T18:00");
            if (form("Расписание", new String[]{"Поезд", "Маршрут", "Отправление (ISO)", "Прибытие (ISO)"}, new JComponent[]{train, route, dep, arr})) {
                try {
                    ScheduleRequest req = new ScheduleRequest();
                    req.setTrainId(((TrainResponse) train.getSelectedItem()).getId());
                    req.setRouteId(((RouteResponse) route.getSelectedItem()).getId());
                    req.setDepartureTime(LocalDateTime.parse(dep.getText()));
                    req.setArrivalTime(LocalDateTime.parse(arr.getText()));
                    post(BASE + "/schedules", req);
                    load.run();
                } catch (Exception ex) { error(ex); }
            }
        });
        edit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { info("Выберите строку"); return; }
            Long id = ((Number) model.getValueAt(row, 0)).longValue();
            try {
                ScheduleResponse current = get(BASE + "/schedules/" + id, ScheduleResponse.class);
                JComboBox<TrainResponse> train = trainCombo();
                JComboBox<RouteResponse> route = routeCombo();
                selectTrain(train, current.getTrain().getId());
                selectRoute(route, current.getRoute().getId());
                JTextField dep = new JTextField(current.getDepartureTime().toString());
                JTextField arr = new JTextField(current.getArrivalTime().toString());
                if (form("Изменить расписание", new String[]{"Поезд", "Маршрут", "Отправление (ISO)", "Прибытие (ISO)"}, new JComponent[]{train, route, dep, arr})) {
                    ScheduleRequest req = new ScheduleRequest();
                    req.setTrainId(((TrainResponse) train.getSelectedItem()).getId());
                    req.setRouteId(((RouteResponse) route.getSelectedItem()).getId());
                    req.setDepartureTime(LocalDateTime.parse(dep.getText()));
                    req.setArrivalTime(LocalDateTime.parse(arr.getText()));
                    put(BASE + "/schedules/" + id, req);
                    load.run();
                }
            } catch (Exception ex) { error(ex); }
        });
        del.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { info("Выберите строку"); return; }
            Long id = ((Number) model.getValueAt(row, 0)).longValue();
            try {
                delete(BASE + "/schedules/" + id);
                load.run();
            } catch (Exception ex) { error(ex); }
        });

        load.run();
        return panel;
    }

    private JPanel ticketPanel() {
        String[] cols = {"ID", "Пассажир", "Место", "Статус", "Рейс"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton add = new JButton("Купить");
        JButton ret = new JButton("Вернуть");
        JButton del = new JButton("Удалить");
        JButton refresh = new JButton("Обновить");
        buttons.add(add); buttons.add(ret); buttons.add(del); buttons.add(refresh);
        panel.add(buttons, BorderLayout.SOUTH);

        Runnable load = () -> {
            try {
                List<TicketResponse> list = getList(BASE + "/tickets", new TypeReference<>() {});
                model.setRowCount(0);
                for (TicketResponse t : list) {
                    model.addRow(new Object[]{
                            t.getId(),
                            t.getPassengerName(),
                            t.getSeatNumber(),
                            t.getStatus(),
                            t.getSchedule().getId() + " (" + t.getSchedule().getRoute().getDepartureStation().getName()
                                    + " → " + t.getSchedule().getRoute().getArrivalStation().getName() + ")"
                    });
                }
            } catch (Exception ex) { error(ex); }
        };

        refresh.addActionListener(e -> load.run());
        add.addActionListener(e -> {
            JTextField name = new JTextField();
            JTextField seat = new JTextField();
            JComboBox<ScheduleResponse> sched = scheduleCombo();
            if (form("Билет", new String[]{"Пассажир", "Место", "Рейс"}, new JComponent[]{name, seat, sched})) {
                try {
                    TicketRequest req = new TicketRequest();
                    req.setPassengerName(name.getText());
                    req.setSeatNumber(Integer.parseInt(seat.getText()));
                    req.setScheduleId(((ScheduleResponse) sched.getSelectedItem()).getId());
                    post(BASE + "/tickets", req);
                    load.run();
                } catch (Exception ex) { error(ex); }
            }
        });
        ret.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { info("Выберите строку"); return; }
            Long id = ((Number) model.getValueAt(row, 0)).longValue();
            try {
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(BASE + "/tickets/" + id + "/return"))
                        .POST(HttpRequest.BodyPublishers.noBody())
                        .build();
                HttpResponse<String> resp = http.send(request, HttpResponse.BodyHandlers.ofString());
                if (resp.statusCode() >= 400) throw new RuntimeException(resp.body());
                load.run();
            } catch (Exception ex) { error(ex); }
        });
        del.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { info("Выберите строку"); return; }
            Long id = ((Number) model.getValueAt(row, 0)).longValue();
            try {
                delete(BASE + "/tickets/" + id);
                load.run();
            } catch (Exception ex) { error(ex); }
        });

        load.run();
        return panel;
    }

    // ===================== HTTP хелперы =====================

    private <T> T get(String url, Class<T> type) throws Exception {
        HttpRequest req = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
        HttpResponse<String> resp = http.send(req, HttpResponse.BodyHandlers.ofString());
        if (resp.statusCode() >= 400) throw new RuntimeException(resp.body());
        return mapper.readValue(resp.body(), type);
    }

    private <T> List<T> getList(String url, TypeReference<List<T>> type) throws Exception {
        HttpRequest req = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
        HttpResponse<String> resp = http.send(req, HttpResponse.BodyHandlers.ofString());
        if (resp.statusCode() >= 400) throw new RuntimeException(resp.body());
        return mapper.readValue(resp.body(), type);
    }

    private void post(String url, Object body) throws Exception {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(mapper.writeValueAsString(body)))
                .build();
        HttpResponse<String> resp = http.send(req, HttpResponse.BodyHandlers.ofString());
        if (resp.statusCode() >= 400) throw new RuntimeException(resp.body());
    }

    private void put(String url, Object body) throws Exception {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(mapper.writeValueAsString(body)))
                .build();
        HttpResponse<String> resp = http.send(req, HttpResponse.BodyHandlers.ofString());
        if (resp.statusCode() >= 400) throw new RuntimeException(resp.body());
    }

    private void delete(String url) throws Exception {
        HttpRequest req = HttpRequest.newBuilder().uri(URI.create(url)).DELETE().build();
        HttpResponse<String> resp = http.send(req, HttpResponse.BodyHandlers.ofString());
        if (resp.statusCode() >= 400) throw new RuntimeException(resp.body());
    }

    // ===================== ComboBox и утилиты =====================

    private JComboBox<StationResponse> stationCombo() {
        JComboBox<StationResponse> cb = new JComboBox<>();
        try {
            for (StationResponse s : getList(BASE + "/stations", new TypeReference<List<StationResponse>>() {})) cb.addItem(s);
        } catch (Exception ex) { error(ex); }
        cb.setRenderer((list, value, index, isSelected, cellHasFocus) ->
                new JLabel(value == null ? "" : value.getName() + " (" + value.getCity() + ")"));
        return cb;
    }

    private JComboBox<TrainResponse> trainCombo() {
        JComboBox<TrainResponse> cb = new JComboBox<>();
        try {
            for (TrainResponse t : getList(BASE + "/trains", new TypeReference<List<TrainResponse>>() {})) cb.addItem(t);
        } catch (Exception ex) { error(ex); }
        cb.setRenderer((list, value, index, isSelected, cellHasFocus) ->
                new JLabel(value == null ? "" : value.getTrainNumber() + " — " + value.getTrainType()));
        return cb;
    }

    private JComboBox<RouteResponse> routeCombo() {
        JComboBox<RouteResponse> cb = new JComboBox<>();
        try {
            for (RouteResponse r : getList(BASE + "/routes", new TypeReference<List<RouteResponse>>() {})) cb.addItem(r);
        } catch (Exception ex) { error(ex); }
        cb.setRenderer((list, value, index, isSelected, cellHasFocus) ->
                new JLabel(value == null ? "" :
                        value.getDepartureStation().getName() + " → " + value.getArrivalStation().getName()));
        return cb;
    }

    private JComboBox<ScheduleResponse> scheduleCombo() {
        JComboBox<ScheduleResponse> cb = new JComboBox<>();
        try {
            for (ScheduleResponse s : getList(BASE + "/schedules", new TypeReference<List<ScheduleResponse>>() {})) cb.addItem(s);
        } catch (Exception ex) { error(ex); }
        cb.setRenderer((list, value, index, isSelected, cellHasFocus) ->
                new JLabel(value == null ? "" : "#" + value.getId() + " " + value.getDepartureTime()));
        return cb;
    }

    private void selectStation(JComboBox<StationResponse> cb, Long id) {
        for (int i = 0; i < cb.getItemCount(); i++) {
            if (cb.getItemAt(i).getId().equals(id)) { cb.setSelectedIndex(i); return; }
        }
    }
    private void selectTrain(JComboBox<TrainResponse> cb, Long id) {
        for (int i = 0; i < cb.getItemCount(); i++) {
            if (cb.getItemAt(i).getId().equals(id)) { cb.setSelectedIndex(i); return; }
        }
    }
    private void selectRoute(JComboBox<RouteResponse> cb, Long id) {
        for (int i = 0; i < cb.getItemCount(); i++) {
            if (cb.getItemAt(i).getId().equals(id)) { cb.setSelectedIndex(i); return; }
        }
    }

    private boolean form(String title, String[] labels, JComponent[] fields) {
        JPanel p = new JPanel(new GridLayout(labels.length, 2, 5, 5));
        for (int i = 0; i < labels.length; i++) {
            p.add(new JLabel(labels[i]));
            p.add(fields[i]);
        }
        int res = JOptionPane.showConfirmDialog(this, p, title, JOptionPane.OK_CANCEL_OPTION);
        return res == JOptionPane.OK_OPTION;
    }

    private void info(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Информация", JOptionPane.INFORMATION_MESSAGE);
    }

    private void error(Throwable t) {
        Throwable root = t;
        while (root.getCause() != null) root = root.getCause();
        JOptionPane.showMessageDialog(this, root.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClientApp().setVisible(true));
    }
}