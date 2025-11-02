package com.bcpraha.prj.hdsm.common.to.resource;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiDataDokumentItemOTO}</p>
 * <p>Description: Data document item TO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 160 $
 * @date 2.5.2013 11:02:05
 */
@PlTO
@BlTO
public interface BCiDataDokumentItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the "data" document
	 */
	Long getDataIdDokument();

	/**
	 * @return the keyword
	 */
	String getKeyword();

	/**
	 * @return description
	 */
	String getDescription();

	/**
	 * @return identifier of the document
	 */
	Long getIdDokument();

	/**
	 * @return name of the document
	 */
	String getDokumentName();

}
