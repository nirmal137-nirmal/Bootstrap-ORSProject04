
package in.co.rays.proj4.controller;

import java.util.List;

import in.co.rays.proj4.bean.VoterBean;
import in.co.rays.proj4.model.VoterModel;
import jakarta.servlet.annotation.WebServlet;

/**
 * Report servlet that generates a Voter list report in PDF or DOC format.
 * Mapped to {@code /ctl/VoterReportCtl}; add {@code ?type=doc} for Word output.
 *
 * @author Nirmal Fayake
 *
 * @version 1.0
 *
 * @see BaseReportCtl
 */
@WebServlet("/ctl/VoterReportCtl")
public class VoterReportCtl extends BaseReportCtl<VoterBean> {

	/**
	 * Fetches all voters from the database.
	 *
	 * @return list of all VoterBean records
	 */
	@Override
	public List<VoterBean> getList() {

		VoterModel model = new VoterModel();

		VoterBean bean = new VoterBean();

		List<VoterBean> voters = model.search(bean, 1, 0);

		return voters;
	}

	/**
	 * Returns the JRXML template path for the voter list report.
	 *
	 * @return {@link ORSView#VOTER_REPORT_VIEW}
	 */
	public String getView() {
		return ORSView.VOTER_REPORT_VIEW;
	}

	/**
	 * Returns the ServletContext cache key for the compiled voter report.
	 *
	 * @return {@code "VOTER_LIST_COMPILED_REPORT"}
	 */
	public String getCompiledReportKey() {
		return "VOTER_LIST_COMPILED_REPORT";
	}

}
