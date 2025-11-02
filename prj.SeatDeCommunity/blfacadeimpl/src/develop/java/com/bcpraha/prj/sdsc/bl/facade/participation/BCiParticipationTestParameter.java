package com.bcpraha.prj.sdsc.bl.facade.participation;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCiParticipationTestParameter}
 * </p>
 * <p>
 * Description: Participation test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.01.2019 15:42
 */
public interface BCiParticipationTestParameter extends BCiCommonTestParameter {

	/**
	 * @return agreement id
	 */
	BCcDataId getAgreementId();

	/**
	 * @return sale competition email
	 */
	String getSaleCompetitionEmail();

	/**
	 * @return salesman type
	 */
	BCnSalesmanType getSalesmanType();

	/**
	 * @return user browse view count
	 */
	Integer getExpectedUserBrowseViewCount();

	/**
	 * @return expected widget list
	 */
	List<BCnWidgetType> getExpectedParticipationWidgetList();

	/**
	 * @return expected dealer widget list
	 */
	List<BCnWidgetType> getExpectedDealerParticipationWidgetList();

	/**
	 * @return expected widget list
	 */
	List<BCnWidgetType> getExpectedUserListWidgetList();

	/**
	 * @return expected exceptions
	 */
	BCiParticipationExpectedException getExpectedException();

}
