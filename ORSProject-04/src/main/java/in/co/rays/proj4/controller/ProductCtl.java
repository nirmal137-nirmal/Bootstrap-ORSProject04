package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.ProductBean;
import in.co.rays.proj4.model.ProductModel;
import in.co.rays.proj4.util.DataUtility;
import in.co.rays.proj4.util.DataValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

/**
 * ProductCtl is a controller class that handles product-related
 * HTTP requests such as adding and updating product information.
 * It extends BaseCtl to provide common controller functionality.
 * 
 * @author Nirmal Fayake
 * 
 * 
 * @version 1.0
 */
@WebServlet("/ctl/ProductCtl")
public class ProductCtl extends BaseCtl<ProductBean, ProductModel> {

	/**
	 * Populates ProductBean with product details received from the request.
	 * 
	 * @param request HttpServletRequest containing product form parameters
	 * @return populated ProductBean object
	 */
	@Override
	protected ProductBean populateBean(HttpServletRequest request) {

		ProductBean bean = new ProductBean();

		bean.setProductName(request.getParameter("productName"));

		bean.setCategory(request.getParameter("category"));

		bean.setPrice(DataUtility.getDouble(request.getParameter("price")));

		bean.setQuantity(DataUtility.getInt(request.getParameter("quantity")));

		bean.setDiscount(DataUtility.getDouble(request.getParameter("discount")));

		populateDTO(bean, request);

		return bean;

	}

	/**
	 * Validates the product form input fields.
	 * Checks whether product name, category, price, quantity,
	 * and discount are provided.
	 * 
	 * @param request HttpServletRequest containing form parameters
	 * @return true if all fields are valid, otherwise false
	 */
	@Override
	protected boolean validate(HttpServletRequest request) {

		boolean pass = true;

		if (DataValidator.isNull(request.getParameter("productName"))) {

			request.setAttribute("productName", "Product Name is required");

			pass = false;

		}

		if (DataValidator.isNull(request.getParameter("category"))) {

			request.setAttribute("category", "category is required");

			pass = false;

		}

		if (DataValidator.isNull(request.getParameter("price"))) {

			request.setAttribute("price", "price is required");

			pass = false;

		}

		if (DataValidator.isNull(request.getParameter("quantity"))) {

			request.setAttribute("quantity", "quantity is required");

			pass = false;

		}

		if (DataValidator.isNull(request.getParameter("discount"))) {

			request.setAttribute("discount", "discount is required");

			pass = false;

		}

		return pass;

	}

	/**
	 * Returns the view page associated with the Product controller.
	 * 
	 * @return product view page path
	 */
	@Override
	public String getView() {

		return ORSView.PRODUCT_VIEW;

	}

	/**
	 * Creates and returns a new ProductModel instance.
	 * 
	 * @return ProductModel object
	 */
	@Override
	public ProductModel getModel() {

		return new ProductModel();

	}

}
