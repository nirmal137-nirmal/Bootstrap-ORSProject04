package in.co.rays.proj4.controller;

import java.util.List;

import in.co.rays.proj4.bean.ProductBean;
import in.co.rays.proj4.model.ProductModel;
import jakarta.servlet.annotation.WebServlet;

/**
 * ProductReportCtl is a report controller class that handles
 * product report generation requests.
 * It extends BaseReportCtl to provide common report functionality.
 * 
 * @author Nirmal Fayake
 * 
 * @version 1.0
 */
@WebServlet("/ctl/ProductReportCtl")
public class ProductReportCtl extends BaseReportCtl<ProductBean>{

	/**
	 * Returns the view page associated with the Product Report controller.
	 * 
	 * @return product report view page path
	 */
	@Override
	public String getView() {

		return ORSView.PRODUCT_REPORT_VIEW;

	}

	/**
	 * Returns the key used to identify the compiled product report.
	 * 
	 * @return compiled product report key
	 */
	@Override
	public String getCompiledReportKey() {

		return "PRODUCT_REPORT_COMPILED_REPORT";

	}

	/**
	 * Retrieves the list of product records from the database
	 * for generating the product report.
	 * 
	 * @return list of ProductBean objects
	 */
	@Override
	public List<ProductBean> getList() {

		 ProductModel model = new ProductModel();

		 ProductBean bean = new ProductBean();

         List<ProductBean> product = model.search(bean, 1, 0);

         return product;

	}

}
