package com.bcpraha.prj.sdsc.pl.controller.community;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdsc.bl.facade.community.BCiReportFacade;

/**
 * <p>
 * Title: {@link BCcReportJsonController}
 * </p>
 * <p>
 * Description: Report json controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.11.2018 16:03
 */
@Controller
@RequestMapping("/report")
public class BCcReportJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiReportFacade reportFacade;

}
