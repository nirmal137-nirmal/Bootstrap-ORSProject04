package in.co.rays.proj4.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.apache.log4j.Logger;

import in.co.rays.proj4.bean.ProductBean;
import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.exception.DuplicateRecordException;
import in.co.rays.proj4.util.JDBCDataSource;

/**
 * ProductModel provides database operations for managing product records. It
 * extends BaseModel to inherit common database functionality.
 * 
 * It supports adding, updating, searching, and filtering product records.
 * 
 * @author Nirmal Fayake
 * 
 * @version 1.0
 */
public class ProductModel extends BaseModel<ProductBean> {

	/** Logger for recording ProductModel operations and errors. */
	public static Logger log = Logger.getLogger(ProductModel.class);

	/**
	 * Adds a new product record to the database. Checks for duplicate product names
	 * before inserting the record. Uses transaction management to commit or roll
	 * back database operations.
	 * 
	 * @param bean ProductBean containing product information
	 * @return generated primary key of the inserted product
	 * @throws ApplicationException     if a database error occurs
	 * @throws DuplicateRecordException if the product name already exists
	 */
	@Override
	public long add(ProductBean bean) throws ApplicationException, DuplicateRecordException {

		log.info("ProductModel add() method started");

		Connection conn = null;

		ProductBean existBean = findByProductName(bean.getProductName());

		if (existBean != null) {

			log.warn("product already exists : " + bean.getProductName());

			throw new DuplicateRecordException("Product Name already exist");

		}

		try {

			log.debug("Getting database connection for adding product");

			conn = JDBCDataSource.getConnection();

			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn
					.prepareStatement("insert into " + getTable() + " values(?,?,?,?,?,?,?,?,?,?)");

			pstmt.setInt(1, nextPk());

			pstmt.setString(2, bean.getProductName());

			pstmt.setString(3, bean.getCategory());

			pstmt.setDouble(4, bean.getPrice());

			pstmt.setInt(5, bean.getQuantity());

			pstmt.setDouble(6, bean.getDiscount());

			pstmt.setString(7, bean.getCreatedBy());

			pstmt.setString(8, bean.getModifiedBy());

			pstmt.setTimestamp(9, bean.getCreatedDatetime());

			pstmt.setTimestamp(10, bean.getModifiedDatetime());

			pstmt.executeUpdate();

			conn.commit();

			log.info("Product added successfully ");

		} catch (Exception e) {

			log.error("Exception while adding product: " + bean.getProductName(), e);

			e.printStackTrace();

			JDBCDataSource.trnRollBack(conn);

		} finally {

			JDBCDataSource.closeConnection(conn);

			log.debug("Database connection closed after add()");

		}

		return bean.getId();

	}

	/**
	 * Updates an existing product record in the database. Checks for duplicate
	 * product names before updating the record. Uses transaction management to
	 * commit or roll back database operations.
	 * 
	 * @param bean ProductBean containing updated product information
	 * @throws ApplicationException     if a database error occurs
	 * @throws DuplicateRecordException if the product name already exists
	 */
	@Override
	public void update(ProductBean bean) throws ApplicationException, DuplicateRecordException {

		log.info("EventModel update() method started for event ID: " + bean.getId());

		Connection conn = null;

		ProductBean existbean = findByProductName(bean.getProductName());

		if (existbean != null && !(existbean.getId() == bean.getId())) {

			log.warn("Duplicate product found while updating event: " + bean.getProductName());

			throw new DuplicateRecordException("Product is already exist");

		}

		try {

			log.debug("Getting database connection for updating Subject");

			conn = JDBCDataSource.getConnection();

			conn.setAutoCommit(false); // Begin transaction

			PreparedStatement pstmt = conn.prepareStatement("UPDATE" + getTable()
					+ "SET PRODUCT_NAME=?,CATEGORY=?,PRICE=?,QUANTITY=?,DISCOUNT=?,MODIFIED_BY=?,MODIFIED_DATETIME=? WHERE ID=?");

			pstmt.setString(1, bean.getProductName());

			pstmt.setString(2, bean.getCategory());

			pstmt.setDouble(4, bean.getPrice());

			pstmt.setInt(5, bean.getQuantity());

			pstmt.setDouble(6, bean.getDiscount());

			pstmt.setString(7, bean.getModifiedBy());

			pstmt.setTimestamp(8, bean.getModifiedDatetime());

			pstmt.setLong(9, bean.getId());

			int i = pstmt.executeUpdate();

			System.out.println(i + " record updated");

			conn.commit(); // End transaction

			log.info("product updated successfully with ID: " + bean.getId());

			pstmt.close();

		} catch (SQLException e) {

			log.error("Exception while updating product ID: " + bean.getId(), e);

			e.printStackTrace();

			JDBCDataSource.trnRollBack(conn);

		} finally {

			JDBCDataSource.closeConnection(conn);

			log.debug("Database connection closed after update()");

		}

	}

	/**
	 * Finds a product record using its unique product name.
	 * 
	 * @param producttName name of the product to search
	 * @return ProductBean containing the matching product record, or null if no
	 *         matching record is found
	 */
	public ProductBean findByProductName(String producttName) {

		ProductBean bean = findByUniqueColumn("product_name", producttName);

		return bean;

	}

	/**
	 * Generates the WHERE clause dynamically based on the provided product search
	 * criteria. Supports filtering by product name, category, price, quantity, and
	 * discount.
	 * 
	 * @param bean ProductBean containing search criteria
	 * @return dynamically generated SQL WHERE condition
	 */
	@Override
	public String getWhereClause(ProductBean bean) {

		StringBuffer sql = new StringBuffer("");

		if (bean != null) {

			if (bean.getProductName() != null && bean.getProductName().length() > 0) {

				sql.append(" and product_name like '" + bean.getProductName() + "%'");

			}

			if (bean.getCategory() != null && bean.getCategory().length() > 0) {

				sql.append(" and category like '" + bean.getCategory() + "%'");

			}

			if (bean.getPrice() > 0) {

				sql.append(" and price = " + bean.getPrice());

			}

			if (bean.getQuantity() > 0) {

				sql.append(" and quantity = " + bean.getQuantity());

			}

			if (bean.getDiscount() > 0) {

				sql.append(" and discount = " + bean.getDiscount());

			}

		}

		return sql.toString();

	}

	/**
	 * Returns the database table name used by ProductModel.
	 * 
	 * @return product table name
	 */
	@Override
	public String getTable() {

		return "st_product";

	}

	/**
	 * Creates and returns a new ProductBean instance.
	 * 
	 * @return new ProductBean object
	 */
	@Override
	public ProductBean getBean() {

		return new ProductBean();

	}

}
