package com.maisonneuve.neonjavafx;

import com.maisonneuve.neonjavafx.util.DatabaseConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class Productcontroller implements Initializable {

    private ObservableList<Product> productList = FXCollections.observableArrayList();

    @FXML private TableView<Product> tableView;
    @FXML private TableColumn<Product, Integer> idCol;
    @FXML private TableColumn<Product, String> nameCol;
    @FXML private TableColumn<Product, Double> priceCol;
    @FXML private TableColumn<Product, Integer> qtyCol;

    @FXML private TextField nameField;
    @FXML private TextField priceField;
    @FXML private TextField quantityField;

    @Override
    public void initialize(URL url, ResourceBundle rb){
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        qtyCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        tableView.setItems(productList);
        loadProduct();
    }

    @FXML
    private void addProduct(){
        String name = nameField.getText().trim();
        String price_text = priceField.getText().trim();
        String quantity_text = quantityField.getText().trim();

        if(name.isEmpty() || price_text.isEmpty() || quantity_text.isEmpty()){
            System.out.println("Erreur ! Veuillez remplir tout les champs");
        }

        try {
            double price = Double.parseDouble(price_text);
            int quantity = Integer.parseInt(quantity_text);

            // INSERT INTO products(name,price,quantity) VALUES ( name,price,quantity )
            // On parle de LMD - Language de Manipulation de Donnee
            String sql = "INSERT INTO products(name,price,quantity) VALUES ( ? , ? , ? )";

            Connection connexion = DatabaseConnection.getConnection();
            PreparedStatement stmt = connexion.prepareStatement(sql);

            stmt.setString(1, name);
            stmt.setDouble(2, price);
            stmt.setInt(3, quantity);

            int result = stmt.executeUpdate();
            if (result > 0) {
                System.out.println("Produit Ajoute !");
                loadProduct();
            }
        }catch(NumberFormatException e){
            System.out.println("Erreur de format de input : "+e.getMessage());
        }catch(SQLException e){
            System.out.println("Erreur de requete SQL : "+e.getMessage());
        }


    }

    private void loadProduct(){
        productList.clear();

        String sql = "SELECT * from Products";

        try{
            Connection connexion = DatabaseConnection.getConnection();
            Statement stmt = connexion.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()){
                Product P = new Product(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("quantity")
                );
                productList.add(P);
            }

            System.out.println("* "+productList.size()+" produits charges");


        }catch(SQLException e){
            System.out.println("Erreur de requete SQL "+e.getMessage());
        }
    }

    @FXML
    private void UpdateProduct(){
        Product selectedProduct = tableView.getSelectionModel().getSelectedItem();

        if(selectedProduct == null){
            System.out.println("Veuillez selectionner un produit !");
            return;
        }

        //nameField.setText(selectedProduct.getName());
        //priceField.setText(String.valueOf(selectedProduct.getPrice()));
        //quantityField.setText(String.valueOf(selectedProduct.getQuantity()));

        // UPDATE Products SET name = ? , price = ? , quantity = ? WHERE id = ?;

        try{
            String name = nameField.getText();
            double price = Double.parseDouble(priceField.getText());
            int quantity = Integer.parseInt(quantityField.getText());

            String sql = "UPDATE Products SET name = ? , price = ? , quantity = ? WHERE id = ?";

            Connection connexion = DatabaseConnection.getConnection();
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setInt(4, selectedProduct.getId());

            stmt.setString(1,name);
            stmt.setDouble(2, price);
            stmt.setInt(3, quantity);

            int result = stmt.executeUpdate();
            if (result > 0 ){
                System.out.println("Modification faite avec success");
                loadProduct();

            }

        }catch(SQLException e){
            System.out.println("Erreur de requete SQL "+e.getMessage());
        }

    }

    @FXML
    private void deleteProduct(){
        Product selectProduct = tableView.getSelectionModel().getSelectedItem();

        if(selectProduct == null){
            System.out.println("Veuillez selectionne un produuit");
            return;
        }

        try{
            // DELETE FROM Products WHERE id = ?;
            String sql = "DELETE FROM Products WHERE id = ?";

            Connection connexion = DatabaseConnection.getConnection();
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setInt(1,selectProduct.getId());

            int result = stmt.executeUpdate();
            if (result > 0){
                System.out.println("Produit supprimer avec success");
                loadProduct();
            }

        }catch(SQLException e){
            System.out.println("Erreur de requete SQL : "+e.getMessage());
        }

    }

    @FXML
    private void clearField(){
        nameField.clear();
        priceField.clear();
        quantityField.clear();
        tableView.getSelectionModel().clearSelection();
    }



}
