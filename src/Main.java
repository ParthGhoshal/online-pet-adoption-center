package src;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class Main {

    // ---------- classes ----------
    static class User {
        String name, password;
        boolean isAdmin;

        User(String name, String password, boolean isAdmin) {
            this.name = name;
            this.password = password;
            this.isAdmin = isAdmin;
        }
    }

    static int petCounter = 1;

    static class Pet {
        int id;
        String name, type, breed, status;
        int age;

        Pet(String name, String type, String breed, int age) {
            this.id = petCounter++;
            this.name = name;
            this.type = type;
            this.breed = breed;
            this.age = age;
            this.status = "Available";
        }
    }

    static class Application {
        User user;
        Pet pet;
        String status = "Pending";

        Application(User user, Pet pet) {
            this.user = user;
            this.pet = pet;
        }
    }

    // ---------- data (stored in lists) ----------
    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Pet> pets = new ArrayList<>();
    static ArrayList<Application> apps = new ArrayList<>();

    public static void main(String[] args) {
        // sample data
        users.add(new User("admin", "admin123", true));
        pets.add(new Pet("Bruno", "Dog", "Labrador", 2));
        pets.add(new Pet("Luna", "Cat", "Persian", 1));
        pets.add(new Pet("Max", "Dog", "Beagle", 3));
        pets.add(new Pet("Mimi", "Cat", "Indian Shorthair", 2));
        pets.add(new Pet("Coco", "Rabbit", "Dutch", 1));

        showLogin();
    }

    // ---------- login window ----------
    static void showLogin() {
        JFrame f = new JFrame("Online Pet Adoption Center - Login");
        f.setSize(320, 220);
        f.setLayout(new GridLayout(5, 2, 5, 5));
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField nameField = new JTextField();
        JPasswordField passField = new JPasswordField();
        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");

        f.add(new JLabel("  Welcome to Pet Adoption"));
        f.add(new JLabel(""));
        f.add(new JLabel("  Username:"));
        f.add(nameField);
        f.add(new JLabel("  Password:"));
        f.add(passField);
        f.add(loginBtn);
        f.add(registerBtn);
        f.add(new JLabel("  admin / admin123"));

        loginBtn.addActionListener(e -> {
            String name = nameField.getText();
            String pass = new String(passField.getPassword());
            for (User u : users) {
                if (u.name.equals(name) && u.password.equals(pass)) {
                    f.dispose();
                    if (u.isAdmin) showAdmin(u);
                    else showUser(u);
                    return;
                }
            }
            JOptionPane.showMessageDialog(f, "Wrong username or password");
        });

        registerBtn.addActionListener(e -> {
            JTextField n = new JTextField();
            JPasswordField p = new JPasswordField();
            Object[] fields = {"Username:", n, "Password:", p};
            int result = JOptionPane.showConfirmDialog(f, fields, "Register", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                String name = n.getText().trim();
                String pass = new String(p.getPassword());
                if (name.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(f, "Fill all fields");
                    return;
                }
                for (User u : users) {
                    if (u.name.equals(name)) {
                        JOptionPane.showMessageDialog(f, "Username already taken");
                        return;
                    }
                }
                users.add(new User(name, pass, false));
                JOptionPane.showMessageDialog(f, "Registered! Now login.");
            }
        });

        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // ---------- fills the table with pets (applies the search filters) ----------
    static void fillPets(DefaultTableModel model, String keyword, String type, int maxAge) {
        model.setRowCount(0);
        for (Pet p : pets) {
            boolean ok = true;
            if (!keyword.isEmpty()
                    && !p.name.toLowerCase().contains(keyword.toLowerCase())
                    && !p.breed.toLowerCase().contains(keyword.toLowerCase())) ok = false;
            if (!type.equals("All") && !p.type.equals(type)) ok = false;
            if (maxAge > 0 && p.age > maxAge) ok = false;

            if (ok) {
                model.addRow(new Object[]{p.id, p.name, p.type, p.breed, p.age, p.status});
            }
        }
    }

    static Pet findPet(int id) {
        for (Pet p : pets) {
            if (p.id == id) return p;
        }
        return null;
    }

    static DefaultTableModel makePetModel() {
        String[] cols = {"ID", "Name", "Type", "Breed", "Age", "Status"};
        return new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
    }

    // ---------- user window ----------
    static void showUser(User user) {
        JFrame f = new JFrame("Pet Adoption Center - Welcome " + user.name);
        f.setSize(700, 450);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // search panel
        JPanel top = new JPanel();
        JTextField keywordField = new JTextField(10);
        JComboBox<String> typeBox = new JComboBox<>(new String[]{"All", "Dog", "Cat", "Rabbit", "Other"});
        JTextField ageField = new JTextField(4);
        JButton searchBtn = new JButton("Search");
        JButton clearBtn = new JButton("Show All");
        top.add(new JLabel("Name/Breed:"));
        top.add(keywordField);
        top.add(new JLabel("Type:"));
        top.add(typeBox);
        top.add(new JLabel("Max Age:"));
        top.add(ageField);
        top.add(searchBtn);
        top.add(clearBtn);

        DefaultTableModel model = makePetModel();
        JTable table = new JTable(model);
        fillPets(model, "", "All", 0);

        // bottom buttons
        JPanel bottom = new JPanel();
        JButton applyBtn = new JButton("Apply to Adopt");
        JButton myAppsBtn = new JButton("My Applications");
        JButton logoutBtn = new JButton("Logout");
        bottom.add(applyBtn);
        bottom.add(myAppsBtn);
        bottom.add(logoutBtn);

        f.add(top, BorderLayout.NORTH);
        f.add(new JScrollPane(table), BorderLayout.CENTER);
        f.add(bottom, BorderLayout.SOUTH);

        searchBtn.addActionListener(e -> {
            int maxAge = 0;
            try {
                if (!ageField.getText().trim().isEmpty()) {
                    maxAge = Integer.parseInt(ageField.getText().trim());
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(f, "Age must be a number");
                return;
            }
            fillPets(model, keywordField.getText().trim(), (String) typeBox.getSelectedItem(), maxAge);
        });

        clearBtn.addActionListener(e -> {
            keywordField.setText("");
            ageField.setText("");
            typeBox.setSelectedIndex(0);
            fillPets(model, "", "All", 0);
        });

        applyBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(f, "Select a pet first");
                return;
            }
            Pet pet = findPet((int) model.getValueAt(row, 0));
            if (!pet.status.equals("Available")) {
                JOptionPane.showMessageDialog(f, "This pet is already adopted");
                return;
            }
            for (Application a : apps) {
                if (a.user == user && a.pet == pet) {
                    JOptionPane.showMessageDialog(f, "You already applied for this pet");
                    return;
                }
            }
            apps.add(new Application(user, pet));
            JOptionPane.showMessageDialog(f, "Application sent for " + pet.name);
        });

        myAppsBtn.addActionListener(e -> {
            DefaultTableModel m = new DefaultTableModel(new String[]{"Pet", "Status"}, 0);
            for (Application a : apps) {
                if (a.user == user) {
                    m.addRow(new Object[]{a.pet.name, a.status});
                }
            }
            JOptionPane.showMessageDialog(f, new JScrollPane(new JTable(m)), "My Applications",
                    JOptionPane.PLAIN_MESSAGE);
        });

        logoutBtn.addActionListener(e -> {
            f.dispose();
            showLogin();
        });

        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // ---------- admin window ----------
    static void showAdmin(User admin) {
        JFrame f = new JFrame("Pet Adoption Center - Admin");
        f.setSize(700, 450);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        DefaultTableModel model = makePetModel();
        JTable table = new JTable(model);
        fillPets(model, "", "All", 0);

        JPanel bottom = new JPanel();
        JButton addBtn = new JButton("Add Pet");
        JButton deleteBtn = new JButton("Delete Pet");
        JButton appsBtn = new JButton("View Applications");
        JButton logoutBtn = new JButton("Logout");
        bottom.add(addBtn);
        bottom.add(deleteBtn);
        bottom.add(appsBtn);
        bottom.add(logoutBtn);

        f.add(new JLabel("  All Pets", JLabel.LEFT), BorderLayout.NORTH);
        f.add(new JScrollPane(table), BorderLayout.CENTER);
        f.add(bottom, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            JTextField n = new JTextField();
            JComboBox<String> t = new JComboBox<>(new String[]{"Dog", "Cat", "Rabbit", "Other"});
            JTextField b = new JTextField();
            JTextField a = new JTextField();
            Object[] fields = {"Name:", n, "Type:", t, "Breed:", b, "Age:", a};
            int result = JOptionPane.showConfirmDialog(f, fields, "Add Pet", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                try {
                    int age = Integer.parseInt(a.getText().trim());
                    if (n.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(f, "Name is required");
                        return;
                    }
                    pets.add(new Pet(n.getText().trim(), (String) t.getSelectedItem(), b.getText().trim(), age));
                    fillPets(model, "", "All", 0);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(f, "Age must be a number");
                }
            }
        });

        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(f, "Select a pet first");
                return;
            }
            Pet pet = findPet((int) model.getValueAt(row, 0));
            int sure = JOptionPane.showConfirmDialog(f, "Delete " + pet.name + "?");
            if (sure == JOptionPane.YES_OPTION) {
                pets.remove(pet);
                apps.removeIf(a -> a.pet == pet); // remove its applications too
                fillPets(model, "", "All", 0);
            }
        });

        appsBtn.addActionListener(e -> showApplications(model));

        logoutBtn.addActionListener(e -> {
            f.dispose();
            showLogin();
        });

        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // ---------- admin applications window ----------
    static void showApplications(DefaultTableModel petModel) {
        JFrame f = new JFrame("Adoption Applications");
        f.setSize(500, 350);

        DefaultTableModel model = new DefaultTableModel(new String[]{"User", "Pet", "Status"}, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        JTable table = new JTable(model);

        Runnable refresh = () -> {
            model.setRowCount(0);
            for (Application a : apps) {
                model.addRow(new Object[]{a.user.name, a.pet.name, a.status});
            }
        };
        refresh.run();

        JPanel bottom = new JPanel();
        JButton approveBtn = new JButton("Approve");
        JButton rejectBtn = new JButton("Reject");
        bottom.add(approveBtn);
        bottom.add(rejectBtn);

        f.add(new JScrollPane(table), BorderLayout.CENTER);
        f.add(bottom, BorderLayout.SOUTH);

        approveBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(f, "Select an application first");
                return;
            }
            Application a = apps.get(row);
            if (!a.pet.status.equals("Available")) {
                JOptionPane.showMessageDialog(f, "This pet is already adopted");
                return;
            }
            a.status = "Approved";
            a.pet.status = "Adopted";
            // reject the other pending applications for the same pet
            for (Application other : apps) {
                if (other != a && other.pet == a.pet && other.status.equals("Pending")) {
                    other.status = "Rejected";
                }
            }
            refresh.run();
            fillPets(petModel, "", "All", 0);
        });

        rejectBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(f, "Select an application first");
                return;
            }
            apps.get(row).status = "Rejected";
            refresh.run();
        });

        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
