package in.co.rays.proj4.controller;

import in.co.rays.proj4.bean.ProductBean;
import in.co.rays.proj4.model.ProductModel;
import in.co.rays.proj4.util.DataUtility;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;

/**
 * ProductListCtl is a controller class that handles product list-related
 * requests such as searching, displaying, and managing product records.
 * It extends BaseListCtl to provide common list controller functionality.
 * 
 * @author Nirmal Fayake
 * 
 * 
 * @version 1.0
 */
@WebServlet("/ctl/ProductListCtl")
public class ProductListCtl extends BaseListCtl<ProductBean, ProductModel> {

	/**
	 * Populates ProductBean with product details received from the request.
	 * 
	 * @param request HttpServletRequest containing product search parameters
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

		return bean;

	}

	/**
	 * Returns the view page associated with the Product List controller.
	 * 
	 * @return product list view page path
	 */
	@Override
	public String getView() {

		return ORSView.PRODUCT_LIST_VIEW;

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
