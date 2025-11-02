package com.bcpraha.prj.hdsm.common.to.common;

import com.bcpraha.common.common.datamng.BCiDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;

/**
 * <p>Title: {@link BCiDataDokumentItemTO}</p>
 * <p>Description: Data document item TO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 2.5.2013 11:02:05
 * @version $Rev: 160 $
 *
 */
public interface BCiDataDokumentItemTO extends BCiDataObject {

	/**
	 * @return the identifier of the "data" document
	 */
	@Nullable(true)
	Long getDataIdDokument();
	
	/**
	 * @return the keyword
	 */
	@Nullable(false)
	String getKeyword();
	
	/**
	 * @return description
	 */
	@Nullable(true)
	String getDescription();
	
}
