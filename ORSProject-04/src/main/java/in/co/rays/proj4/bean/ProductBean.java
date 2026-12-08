package in.co.rays.proj4.bean;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * ProductBean is a JavaBean class that represents product information. It
 * extends BaseBean to inherit common database properties.
 * 
 * @author Nirmal Fayake
 * 
 * @version 1.0
 */
public class ProductBean extends BaseBean {

	/** Name of the product. */
	public String productName;

	/** Category of the product. */
	public String category;

	/** Price of the product. */
	public double price;

	/** Available quantity of the product. */
	public int quantity;

	/** Discount percentage applied to the product. */
	public double discount;

	/**
	 * Returns the product name.
	 * 
	 * @return product name
	 */
	public String getProductName() {

		return productName;

	}

	/**
	 * Sets the product name.
	 * 
	 * @param productName name of the product
	 */
	public void setProductName(String productName) {

		this.productName = productName;

	}

	/**
	 * Returns the product category.
	 * 
	 * @return product category
	 */
	public String getCategory() {

		return category;

	}

	/**
	 * Sets the product category.
	 * 
	 * @param category category of the product
	 */
	public void setCategory(String category) {

		this.category = category;

	}

	/**
	 * Returns the product price.
	 * 
	 * @return product price
	 */
	public double getPrice() {

		return price;

	}

	/**
	 * Sets the product price.
	 * 
	 * @param price price of the product
	 */
	public void setPrice(double price) {

		this.price = price;

	}

	/**
	 * Returns the available product quantity.
	 * 
	 * @return product quantity
	 */
	public int getQuantity() {

		return quantity;

	}

	/**
	 * Sets the available product quantity.
	 * 
	 * @param quantity available quantity of the product
	 */
	public void setQuantity(int quantity) {

		this.quantity = quantity;

	}

	/**
	 * Returns the product discount.
	 * 
	 * @return product discount
	 */
	public double getDiscount() {

		return discount;

	}

	/**
	 * Sets the product discount.
	 * 
	 * @param discount discount percentage of the product
	 */
	public void setDiscount(double discount) {

		this.discount = discount;

	}

	/**
	 * Populates ProductBean properties using the given ResultSet. It retrieves
	 * product details from the database.
	 * 
	 * @param rs ResultSet containing product record information
	 */
	@Override
	public void setResultSet(ResultSet rs) {

		super.setResultSet(rs);

		try {

			setProductName(rs.getString("product_name"));

			setCategory(rs.getString("category"));

			setPrice(rs.getDouble("price"));

			setQuantity(rs.getInt("quantity"));

			setDiscount(rs.getDouble("discount"));

		} catch (SQLException e) {

			e.printStackTrace();

		}

	}

	/**
	 * Returns the display value of the product for dropdown lists.
	 * 
	 * @return product display value
	 */
	@Override
	public String getValue() {

		return null;

	}

}
