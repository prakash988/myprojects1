package com.bcpraha.prj.psafs.bl.common.to.news;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;


/**
 * <p>Title: {@link BCiNewsItemOTO}</p>
 * <p>Description: News item OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 13.3.2013 7:27:47
 * @version $Rev$
 *
 */
@BlTO
@PlTO(idProperty = "newsId")
public interface BCiNewsItemOTO extends BCiOutputDataObject {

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
	 * @return identifier of the car 
	 */
	Boolean getIsActive();
	
	/**
	 * @return validity of the news 
	 */
	Date getValidSince();

	/**
	 * @return validity of the news 
	 */
	Date getValidUntil();
	
	/**
	 * @return <code>true</code> if the document is attached; <code>false</code> otherwise
	 */
	boolean getIsDocumentAttached();
	
	/**
	 * @return Name of the document (if it is attached)
	 */
	String getDocumentName();
}
