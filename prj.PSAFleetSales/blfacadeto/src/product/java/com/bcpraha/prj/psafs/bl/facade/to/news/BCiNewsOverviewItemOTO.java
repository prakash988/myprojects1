package com.bcpraha.prj.psafs.bl.facade.to.news;

import java.util.Date;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewsOverviewItemOTO}
 * </p>
 * <p>
 * Description: News overview item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 7.2.2013 13:50:25
 * @version $Rev$
 */
@PlTO
public interface BCiNewsOverviewItemOTO extends BCiOutputDataObject {

	/**
	 * @return identifier of the news
	 */
	BCcDataId getNewsId();

	/**
	 * @return the title of the news
	 */
	String getTitle();

	/**
	 * @return the description of the news
	 */
	String getDescription();

	/**
	 * @return validity of the news
	 */
	Date getValidSince();

	/**
	 * @return validity of the news
	 */
	Date getValidUntil();

	/**
	 * @return document descriptor
	 */
	BCiKeyValueOTO<BCcDataId, String> getDocument();
	
}
