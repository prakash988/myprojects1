package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionDocumentType;

/**
 * <p>
 * Title: {@link BCiPromoteActionTocDocumentReportDataOTO}
 * </p>
 * <p>
 * Description: Promote Action Toc Document Report Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 12.09.2022 9:12
 */
public interface BCiPromoteActionTocDocumentReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return document type
	 */
	BCnPromoteActionSectionDocumentType getDocumentType();

	/**
	 * Gets promote action name
	 *
	 * @return promote action name
	 */
	String getPromoteActionName();

	/**
	 * Gets promote action car brand
	 *
	 * @return promote action car brand
	 */
	BCnPromoteActionCarBrand getPromoteActionCarBrand();

	/**
	 * Gets promote action version valid since
	 *
	 * @return promote action version valid since
	 */
	Date getPromoteActionVersionValidSince();

	/**
	 * Gets promote action version valid until
	 *
	 * @return promote action version valid until
	 */
	Date getPromoteActionVersionValidUntil();

	/**
	 * Gets promote action version number
	 *
	 * @return promote action version number
	 */
	Integer getPromoteActionVersionNumber();

	/**
	 * Gets changed at
	 *
	 * @return changed at
	 */
	Date getChangedAt();

	/**
	 * Gets description
	 *
	 * @return description
	 */
	String getDescription();

	/**
	 * Gets item list
	 *
	 * @return item list
	 */
	List<BCiPromoteActionTocDocumentReportItemOTO> getItemList();

}
