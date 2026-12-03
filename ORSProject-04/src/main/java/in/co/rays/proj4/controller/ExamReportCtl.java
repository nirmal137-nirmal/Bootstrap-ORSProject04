package in.co.rays.proj4.controller;

import java.util.List;

import in.co.rays.proj4.bean.ExamBean;
import in.co.rays.proj4.model.ExamModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/ctl/ExamReportCtl")
public class ExamReportCtl extends BaseReportCtl<ExamBean> {

	@Override
	public String getView() {
		return ORSView.EXAM_REPORT_VIEW;
	}

	@Override
	public String getCompiledReportKey() {
		return "EXAM_LIST_COMPILED_REPORT";
	}

	@Override
	public List<ExamBean> getList() {
		ExamModel model = new ExamModel();

		ExamBean bean = new ExamBean();

		List<ExamBean> exam = model.search(bean, 1, 0);
		return exam;
	}

}
